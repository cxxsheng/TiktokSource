package com.byted.cast.jmdns;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Logger;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.ILibraryLoader;
import com.byted.cast.common.threadpool.CastThreadExecutorsUtils;
import com.byted.cast.common.threadpool.CastThreadFactory;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.discovery.mdns.INsdHelper;
import com.ss.cast.discovery.mdns.NsdListener;
import com.ss.cast.discovery.mdns.NsdService;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.jmdns.JmDNS;
import javax.jmdns.ServiceEvent;
import javax.jmdns.ServiceInfo;
import javax.jmdns.ServiceListener;
import javax.jmdns.logger.ILogger;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class JmDNSHelper implements INsdHelper {
    public static final Executor mExecutor = CastThreadExecutorsUtils.newSingleThreadExecutor(new CastThreadFactory("JmDNSHelper"));
    public static volatile JmDNSHelper mInstance;
    public final Context mContext;
    public NsdListener mNsdListener;
    public TeaEventTrack mTeaEventTrack;
    public boolean mEnableLog = true;
    public final List<JmDNS> mJmDNSIntfs = new LinkedList();
    public boolean mCacheService = true;
    public final long CACHE_TTL = 120000;
    public List<ResolvedCache> mResolvedCacheList = new LinkedList();
    public final List<SourceServiceListenerPair> mServiceListenerList = Collections.synchronizedList(new LinkedList());
    public final List<SinkServiceInfoPair> mServiceInfoList = Collections.synchronizedList(new LinkedList());
    public volatile WifiManager.MulticastLock multicastLock = null;
    public boolean mMulticastLockAcquired = false;

    /* renamed from: com_byted_cast_jmdns_JmDNSHelper_-460531769_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m215x6d791f40(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-460531769);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    /* renamed from: com_byted_cast_jmdns_JmDNSHelper_-460531769_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m216x13df2081(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-460531769);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: com_byted_cast_jmdns_JmDNSHelper_-460531769_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m217x6e2550bb() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-460531769);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public int getNsdHelperType() {
        return 3;
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void setLibraryLoader(ILibraryLoader iLibraryLoader) {
    }

    public class JmDNSServiceListener implements ServiceListener {
        public ContextManager.CastContext mCastContext;
        public final NsdListener mListener;

        public NsdListener getNsdListener() {
            return this.mListener;
        }

        @Override // javax.jmdns.ServiceListener
        public void serviceAdded(ServiceEvent serviceEvent) throws JSONException {
            String str;
            JmDNSHelper jmDNSHelper = JmDNSHelper.this;
            ContextManager.CastContext castContext = this.mCastContext;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("serviceAdded: event=");
            sb.append(serviceEvent.getInfo());
            jmDNSHelper.LogI(castContext, "JmDNSHelper", StringBuilderCache.release(sb));
            ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Service_Found", String.format(Locale.SIMPLIFIED_CHINESE, "name:%s, type:%s", serviceEvent.getName(), serviceEvent.getType()));
            ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Start_Resolve", String.format(Locale.SIMPLIFIED_CHINESE, "name:%s, type:%s", serviceEvent.getName(), serviceEvent.getType()));
            for (JmDNS jmDNS : JmDNSHelper.this.mJmDNSIntfs) {
                if (serviceEvent.getDNS() == jmDNS) {
                    JmDNSHelper jmDNSHelper2 = JmDNSHelper.this;
                    ContextManager.CastContext castContext2 = this.mCastContext;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("requestServiceInfo: addr=");
                    sb2.append(jmDNS.getHostName());
                    jmDNSHelper2.LogI(castContext2, "JmDNSHelper", StringBuilderCache.release(sb2));
                    jmDNS.requestServiceInfo(serviceEvent.getInfo().getType(), serviceEvent.getInfo().getName());
                }
            }
            if (this.mListener != null) {
                String name = serviceEvent.getInfo().getName();
                String strReplace = serviceEvent.getInfo().getType().replace(".local.", "");
                String domain = serviceEvent.getInfo().getDomain();
                InetAddress inetAddress = null;
                if (serviceEvent.getInfo().getHostAddresses() != null && serviceEvent.getInfo().getHostAddresses().length > 0) {
                    str = serviceEvent.getInfo().getHostAddresses()[0];
                } else {
                    str = null;
                }
                String server = serviceEvent.getInfo().getServer();
                int port = serviceEvent.getInfo().getPort();
                if (serviceEvent.getInfo().getInetAddresses() != null && serviceEvent.getInfo().getInetAddresses().length > 0) {
                    inetAddress = serviceEvent.getInfo().getInetAddresses()[0];
                }
                HashMap map = new HashMap();
                if (serviceEvent.getInfo().hasData()) {
                    Enumeration<String> propertyNames = serviceEvent.getInfo().getPropertyNames();
                    while (propertyNames.hasMoreElements()) {
                        String strNextElement = propertyNames.nextElement();
                        map.put(strNextElement, serviceEvent.getInfo().getPropertyBytes(strNextElement));
                    }
                }
                NsdService nsdService = new NsdService(name, strReplace, domain, str, server, port, inetAddress, map);
                JmDNSHelper jmDNSHelper3 = JmDNSHelper.this;
                ContextManager.CastContext castContext3 = this.mCastContext;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onNsdServiceFound: service=");
                sb3.append(nsdService);
                jmDNSHelper3.LogI(castContext3, "JmDNSHelper", StringBuilderCache.release(sb3));
                this.mListener.onNsdServiceFound(nsdService);
            }
        }

        public void serviceRecovered(ServiceEvent serviceEvent) throws JSONException {
            String str;
            JmDNSHelper jmDNSHelper = JmDNSHelper.this;
            ContextManager.CastContext castContext = this.mCastContext;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("serviceRecovered: event=");
            sb.append(serviceEvent.getInfo());
            jmDNSHelper.LogI(castContext, "JmDNSHelper", StringBuilderCache.release(sb));
            ListIterator<SourceServiceListenerPair> listIterator = JmDNSHelper.this.mServiceListenerList.listIterator();
            while (listIterator.hasNext()) {
                SourceServiceListenerPair next = listIterator.next();
                JmDNSHelper jmDNSHelper2 = JmDNSHelper.this;
                ContextManager.CastContext castContext2 = this.mCastContext;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("serviceRecovered [Loop] curType=");
                sb2.append(next.serviceType);
                sb2.append(" tarType=");
                sb2.append(serviceEvent.getType());
                jmDNSHelper2.LogI(castContext2, "JmDNSHelper", StringBuilderCache.release(sb2));
                if (next.serviceType.equals(serviceEvent.getType())) {
                    JmDNSHelper jmDNSHelper3 = JmDNSHelper.this;
                    ContextManager.CastContext castContext3 = this.mCastContext;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("serviceRecovered [Hit] serviceType=");
                    sb3.append(next.serviceType);
                    sb3.append(" isServiceFound=");
                    sb3.append(next.isServiceFound);
                    jmDNSHelper3.LogI(castContext3, "JmDNSHelper", StringBuilderCache.release(sb3));
                    if (next.isServiceFound) {
                        ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Service_Resolved_Ext", String.format(Locale.SIMPLIFIED_CHINESE, "name:%s, type:%s, domain:%s", serviceEvent.getInfo().getName(), serviceEvent.getInfo().getType(), serviceEvent.getInfo().getDomain()));
                    } else {
                        ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Service_Resolved", String.format(Locale.SIMPLIFIED_CHINESE, "name:%s, type:%s, domain:%s", serviceEvent.getInfo().getName(), serviceEvent.getInfo().getType(), serviceEvent.getInfo().getDomain()));
                        next.isServiceFound = true;
                    }
                }
            }
            if (this.mListener != null) {
                String name = serviceEvent.getInfo().getName();
                String strReplace = serviceEvent.getInfo().getType().replace(".local.", "");
                String domain = serviceEvent.getInfo().getDomain();
                InetAddress inetAddress = null;
                if (serviceEvent.getInfo().getHostAddresses() != null && serviceEvent.getInfo().getHostAddresses().length > 0) {
                    str = serviceEvent.getInfo().getHostAddresses()[0];
                } else {
                    str = null;
                }
                String server = serviceEvent.getInfo().getServer();
                int port = serviceEvent.getInfo().getPort();
                if (serviceEvent.getInfo().getInetAddresses() != null && serviceEvent.getInfo().getInetAddresses().length > 0) {
                    inetAddress = serviceEvent.getInfo().getInetAddresses()[0];
                }
                HashMap map = new HashMap();
                if (serviceEvent.getInfo().hasData()) {
                    Enumeration<String> propertyNames = serviceEvent.getInfo().getPropertyNames();
                    while (propertyNames.hasMoreElements()) {
                        String strNextElement = propertyNames.nextElement();
                        map.put(strNextElement, serviceEvent.getInfo().getPropertyBytes(strNextElement));
                    }
                }
                NsdService nsdService = new NsdService(name, strReplace, domain, str, server, port, inetAddress, map);
                JmDNSHelper jmDNSHelper4 = JmDNSHelper.this;
                ContextManager.CastContext castContext4 = this.mCastContext;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onNsdServiceResolved: service=");
                sb4.append(nsdService);
                jmDNSHelper4.LogI(castContext4, "JmDNSHelper", StringBuilderCache.release(sb4));
                this.mListener.onNsdServiceResolved(nsdService);
            }
        }

        @Override // javax.jmdns.ServiceListener
        public void serviceRemoved(ServiceEvent serviceEvent) throws JSONException {
            String str;
            JmDNSHelper jmDNSHelper = JmDNSHelper.this;
            ContextManager.CastContext castContext = this.mCastContext;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("serviceRemoved: event=");
            sb.append(serviceEvent.getInfo());
            jmDNSHelper.LogI(castContext, "JmDNSHelper", StringBuilderCache.release(sb));
            JmDNSHelper.this.updateCacheMap(0L, serviceEvent);
            ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Service_Lost", String.format(Locale.SIMPLIFIED_CHINESE, "name:%s, type:%s, domain:%s", serviceEvent.getInfo().getName(), serviceEvent.getInfo().getType(), serviceEvent.getInfo().getDomain()));
            if (this.mListener != null) {
                String name = serviceEvent.getInfo().getName();
                String strReplace = serviceEvent.getInfo().getType().replace(".local.", "");
                String domain = serviceEvent.getInfo().getDomain();
                InetAddress inetAddress = null;
                if (serviceEvent.getInfo().getHostAddresses() != null && serviceEvent.getInfo().getHostAddresses().length > 0) {
                    str = serviceEvent.getInfo().getHostAddresses()[0];
                } else {
                    str = null;
                }
                String server = serviceEvent.getInfo().getServer();
                int port = serviceEvent.getInfo().getPort();
                if (serviceEvent.getInfo().getInetAddresses() != null && serviceEvent.getInfo().getInetAddresses().length > 0) {
                    inetAddress = serviceEvent.getInfo().getInetAddresses()[0];
                }
                HashMap map = new HashMap();
                if (serviceEvent.getInfo().hasData()) {
                    Enumeration<String> propertyNames = serviceEvent.getInfo().getPropertyNames();
                    while (propertyNames.hasMoreElements()) {
                        String strNextElement = propertyNames.nextElement();
                        map.put(strNextElement, serviceEvent.getInfo().getPropertyBytes(strNextElement));
                    }
                }
                NsdService nsdService = new NsdService(name, strReplace, domain, str, server, port, inetAddress, map);
                JmDNSHelper jmDNSHelper2 = JmDNSHelper.this;
                ContextManager.CastContext castContext2 = this.mCastContext;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onNsdServiceLost: service=");
                sb2.append(nsdService);
                jmDNSHelper2.LogI(castContext2, "JmDNSHelper", StringBuilderCache.release(sb2));
                this.mListener.onNsdServiceLost(nsdService);
            }
        }

        @Override // javax.jmdns.ServiceListener
        public void serviceResolved(ServiceEvent serviceEvent) throws JSONException {
            String str;
            JmDNSHelper jmDNSHelper = JmDNSHelper.this;
            ContextManager.CastContext castContext = this.mCastContext;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("serviceResolved: event=");
            sb.append(serviceEvent.getInfo());
            jmDNSHelper.LogI(castContext, "JmDNSHelper", StringBuilderCache.release(sb));
            JmDNSHelper.this.updateCacheMap(System.currentTimeMillis(), serviceEvent);
            ListIterator<SourceServiceListenerPair> listIterator = JmDNSHelper.this.mServiceListenerList.listIterator();
            while (listIterator.hasNext()) {
                SourceServiceListenerPair next = listIterator.next();
                JmDNSHelper jmDNSHelper2 = JmDNSHelper.this;
                ContextManager.CastContext castContext2 = this.mCastContext;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("serviceResolved [Loop] curType=");
                sb2.append(next.serviceType);
                sb2.append(" tarType=");
                sb2.append(serviceEvent.getType());
                jmDNSHelper2.LogI(castContext2, "JmDNSHelper", StringBuilderCache.release(sb2));
                if (next.serviceType.equals(serviceEvent.getType())) {
                    JmDNSHelper jmDNSHelper3 = JmDNSHelper.this;
                    ContextManager.CastContext castContext3 = this.mCastContext;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("serviceResolved [Hit] serviceType=");
                    sb3.append(next.serviceType);
                    sb3.append(" isServiceFound=");
                    sb3.append(next.isServiceFound);
                    jmDNSHelper3.LogI(castContext3, "JmDNSHelper", StringBuilderCache.release(sb3));
                    if (next.isServiceFound) {
                        ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Service_Resolved_Ext", String.format(Locale.SIMPLIFIED_CHINESE, "name:%s, type:%s, domain:%s", serviceEvent.getInfo().getName(), serviceEvent.getInfo().getType(), serviceEvent.getInfo().getDomain()));
                    } else {
                        ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Service_Resolved", String.format(Locale.SIMPLIFIED_CHINESE, "name:%s, type:%s, domain:%s", serviceEvent.getInfo().getName(), serviceEvent.getInfo().getType(), serviceEvent.getInfo().getDomain()));
                        next.isServiceFound = true;
                    }
                }
            }
            if (this.mListener != null) {
                String name = serviceEvent.getInfo().getName();
                String strReplace = serviceEvent.getInfo().getType().replace(".local.", "");
                String domain = serviceEvent.getInfo().getDomain();
                InetAddress inetAddress = null;
                if (serviceEvent.getInfo().getHostAddresses() != null && serviceEvent.getInfo().getHostAddresses().length > 0) {
                    str = serviceEvent.getInfo().getHostAddresses()[0];
                } else {
                    str = null;
                }
                String server = serviceEvent.getInfo().getServer();
                int port = serviceEvent.getInfo().getPort();
                if (serviceEvent.getInfo().getInetAddresses() != null && serviceEvent.getInfo().getInetAddresses().length > 0) {
                    inetAddress = serviceEvent.getInfo().getInetAddresses()[0];
                }
                HashMap map = new HashMap();
                if (serviceEvent.getInfo().hasData()) {
                    Enumeration<String> propertyNames = serviceEvent.getInfo().getPropertyNames();
                    while (propertyNames.hasMoreElements()) {
                        String strNextElement = propertyNames.nextElement();
                        map.put(strNextElement, serviceEvent.getInfo().getPropertyBytes(strNextElement));
                    }
                }
                NsdService nsdService = new NsdService(name, strReplace, domain, str, server, port, inetAddress, map);
                JmDNSHelper jmDNSHelper4 = JmDNSHelper.this;
                ContextManager.CastContext castContext4 = this.mCastContext;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onNsdServiceResolved: service=");
                sb4.append(nsdService);
                jmDNSHelper4.LogI(castContext4, "JmDNSHelper", StringBuilderCache.release(sb4));
                this.mListener.onNsdServiceResolved(nsdService);
            }
        }

        public JmDNSServiceListener(ContextManager.CastContext castContext, NsdListener nsdListener) {
            this.mCastContext = castContext;
            this.mListener = nsdListener;
        }
    }

    private void initJmdnsLogger() {
        JmDNS.setLogLevel(Logger.getLogLevel());
        JmDNS.setLogger(new ILogger() { // from class: com.byted.cast.jmdns.JmDNSHelper.1
            @Override // javax.jmdns.logger.ILogger
            public void debug(String str, String str2) {
                Logger.d(str, str2);
            }

            @Override // javax.jmdns.logger.ILogger
            public void info(String str, String str2) {
                Logger.i(str, str2);
            }

            @Override // javax.jmdns.logger.ILogger
            public void verbose(String str, String str2) {
                Logger.v(str, str2);
            }

            @Override // javax.jmdns.logger.ILogger
            public void warn(String str, String str2) {
                Logger.w(str, str2);
            }

            @Override // javax.jmdns.logger.ILogger
            public void error(String str, String str2) {
                Logger.e(str, str2);
            }

            @Override // javax.jmdns.logger.ILogger
            public void error(String str, String str2, Throwable th) {
                Logger.e(str, str2, th);
            }

            @Override // javax.jmdns.logger.ILogger
            public void warn(String str, String str2, Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(th.getMessage());
                Logger.w(str, StringBuilderCache.release(sb));
            }
        });
    }

    public void acquireMulticastLock() {
        if (!this.mMulticastLockAcquired && this.multicastLock != null) {
            Logger.i("JmDNSHelper", "acquireMulticastLock");
            this.mMulticastLockAcquired = true;
            this.multicastLock.acquire();
        }
    }

    public void releaseMulticastLock() {
        if (this.mMulticastLockAcquired && this.multicastLock != null) {
            Logger.i("JmDNSHelper", "releaseMulticastLock");
            try {
                this.multicastLock.release();
            } catch (Throwable unused) {
                Logger.w("JmDNSHelper", "multicastLock may be already released, ignore it");
            }
            this.mMulticastLockAcquired = false;
        }
    }

    private void initMultiWifiLock() {
        try {
            for (String str : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.mContext.getPackageManager(), this.mContext.getPackageName(), 4096).requestedPermissions) {
                if ("android.permission.CHANGE_WIFI_MULTICAST_STATE".equals(str)) {
                    if (this.multicastLock == null) {
                        synchronized (this) {
                            if (this.multicastLock == null) {
                                WifiManager wifiManager = (WifiManager) this.mContext.getApplicationContext().getSystemService("wifi");
                                if (wifiManager == null) {
                                    Logger.w("JmDNSHelper", "Can't get WIFI Service");
                                    return;
                                }
                                this.multicastLock = wifiManager.createMulticastLock("DnssdHelper");
                                this.multicastLock.setReferenceCounted(true);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("initMultiWifiLock:");
                                sb.append(this.multicastLock);
                                Logger.i("JmDNSHelper", StringBuilderCache.release(sb));
                            }
                            return;
                        }
                    }
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void initJmDNS() {
        initJmdnsLogger();
        Enumeration enumerationM217x6e2550bb = m217x6e2550bb();
        boolean z = true;
        while (enumerationM217x6e2550bb.hasMoreElements()) {
            NetworkInterface networkInterface = (NetworkInterface) enumerationM217x6e2550bb.nextElement();
            Enumeration enumerationM216x13df2081 = m216x13df2081(networkInterface);
            while (enumerationM216x13df2081.hasMoreElements()) {
                InetAddress inetAddress = (InetAddress) enumerationM216x13df2081.nextElement();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initJmDNS [Loop] intf=");
                sb.append(networkInterface);
                sb.append(" inetAddress=");
                sb.append(inetAddress);
                LogD("JmDNSHelper", StringBuilderCache.release(sb));
                if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address) && (z || networkInterface.getName().contains("ap") || networkInterface.getName().contains("wlan") || networkInterface.getName().contains("eth") || networkInterface.getDisplayName().contains("ap") || networkInterface.getDisplayName().contains("wlan") || networkInterface.getDisplayName().contains("eth"))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initJmDNS [Hit] inetAddress=");
                    sb2.append(m215x6d791f40(inetAddress));
                    LogD("JmDNSHelper", StringBuilderCache.release(sb2));
                    JmDNS jmDNSCreate = JmDNS.create(inetAddress);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("initJmDNS [Created] inetAddress=");
                    sb3.append(m215x6d791f40(inetAddress));
                    LogI("JmDNSHelper", StringBuilderCache.release(sb3));
                    this.mJmDNSIntfs.add(jmDNSCreate);
                    z = false;
                }
            }
        }
        LogI("JmDNSHelper", "initJmDNS [Done]");
    }

    public class DiscoveryTask implements Runnable {
        public CallbackRunnable _d_p;
        public ContextManager.CastContext mCastContext;
        public NsdListener mListener;
        public String mServiceName;
        public String mServiceType;

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            StringBuilder sb;
            String str;
            JmDNSServiceListener jmDNSServiceListener = JmDNSHelper.this.new JmDNSServiceListener(this.mCastContext, this.mListener);
            if (this.mServiceType.endsWith(".")) {
                sb = StringBuilderCache.get();
                sb.append(this.mServiceType);
                str = "local.";
            } else {
                sb = StringBuilderCache.get();
                sb.append(this.mServiceType);
                str = ".local.";
            }
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Start_Discovery", String.format(Locale.SIMPLIFIED_CHINESE, "type:%s, name:%s", this.mServiceType, this.mServiceName));
            JmDNSHelper.this.mServiceListenerList.add(new SourceServiceListenerPair(strRelease, jmDNSServiceListener));
            JmDNSHelper.this.recoverCacheMap(jmDNSServiceListener, strRelease);
            try {
                JmDNSHelper.this.acquireMulticastLock();
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                if (JmDNSHelper.this.mJmDNSIntfs.isEmpty()) {
                    JmDNSHelper.this.initJmDNS();
                }
                JmDNSHelper.this.LogI(this.mCastContext, "JmDNSHelper", "startDiscovery [Start] formatServiceType=" + strRelease + " serviceName=" + this.mServiceName + " listener=" + this.mListener);
                Iterator<JmDNS> it = JmDNSHelper.this.mJmDNSIntfs.iterator();
                while (it.hasNext()) {
                    it.next().addServiceListener(strRelease, jmDNSServiceListener);
                }
                JmDNSHelper jmDNSHelper = JmDNSHelper.this;
                ContextManager.CastContext castContext = this.mCastContext;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startDiscovery [Done] formatServiceType=");
                sb2.append(strRelease);
                sb2.append(" serviceName=");
                sb2.append(this.mServiceName);
                sb2.append(" listener=");
                sb2.append(this.mListener);
                jmDNSHelper.LogI(castContext, "JmDNSHelper", StringBuilderCache.release(sb2));
            } catch (Exception e2) {
                JmDNSHelper jmDNSHelper2 = JmDNSHelper.this;
                ContextManager.CastContext castContext2 = this.mCastContext;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startDiscovery [Error] formatServiceType=");
                sb3.append(strRelease);
                sb3.append(" serviceName=");
                sb3.append(this.mServiceName);
                sb3.append(" listener=");
                sb3.append(this.mListener);
                jmDNSHelper2.LogI(castContext2, "JmDNSHelper", StringBuilderCache.release(sb3));
                e2.printStackTrace();
                String str2 = String.format(Locale.SIMPLIFIED_CHINESE, "type:%s, name:%s, exception:%s", this.mServiceType, this.mServiceName, Log.getStackTraceString(e2));
                ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Service_Discovery_Failure", str2);
                NsdListener nsdListener = this.mListener;
                if (nsdListener != null) {
                    nsdListener.onNsdError(str2, 266242, nsdListener.getClass().getName());
                    JmDNSHelper jmDNSHelper3 = JmDNSHelper.this;
                    ContextManager.CastContext castContext3 = this.mCastContext;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("startDiscovery [Error] onNsdError: errorMessage=");
                    sb4.append(str2);
                    sb4.append(" errorCode=");
                    sb4.append(266241);
                    sb4.append(" errorSource=");
                    sb4.append(this.mListener.getClass().getName());
                    jmDNSHelper3.LogI(castContext3, "JmDNSHelper", StringBuilderCache.release(sb4));
                }
            }
        }

        public DiscoveryTask(ContextManager.CastContext castContext, String str, String str2, NsdListener nsdListener) {
            this.mCastContext = castContext;
            this.mServiceName = str;
            this.mServiceType = str2;
            this.mListener = nsdListener == null ? JmDNSHelper.this.mNsdListener : nsdListener;
        }
    }

    public class RegisterTask implements Runnable {
        public CallbackRunnable _d_p;
        public Map<String, String> mAttrs;
        public NsdListener mListener;
        public int mPort;
        public String mServiceName;
        public String mServiceType;

        /* JADX WARN: Removed duplicated region for block: B:43:0x0273  */
        /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 692
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.jmdns.JmDNSHelper.RegisterTask.run():void");
        }

        public RegisterTask(String str, String str2, int i, Map<String, String> map, NsdListener nsdListener) {
            HashMap map2;
            this.mServiceName = str;
            this.mServiceType = str2;
            this.mPort = i;
            if (map == null) {
                map2 = null;
            } else {
                map2 = new HashMap(map);
            }
            this.mAttrs = map2;
            this.mListener = nsdListener == null ? JmDNSHelper.this.mNsdListener : nsdListener;
        }
    }

    public class StopDiscoveryTask implements Runnable {
        public CallbackRunnable _d_p;
        public ContextManager.CastContext mCastContext;
        public String mServiceType;

        @Override // java.lang.Runnable
        public void run() throws JSONException, IOException {
            String str = this.mServiceType;
            if (str == null) {
                JmDNSHelper jmDNSHelper = JmDNSHelper.this;
                ContextManager.CastContext castContext = this.mCastContext;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stopDiscovery [Start] size=");
                sb.append(JmDNSHelper.this.mServiceListenerList.size());
                jmDNSHelper.LogI(castContext, "JmDNSHelper", StringBuilderCache.release(sb));
                for (SourceServiceListenerPair sourceServiceListenerPair : JmDNSHelper.this.mServiceListenerList) {
                    JmDNSHelper jmDNSHelper2 = JmDNSHelper.this;
                    ContextManager.CastContext castContext2 = this.mCastContext;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("stopDiscovery serviceType=");
                    sb2.append(sourceServiceListenerPair.serviceType);
                    sb2.append(" listener=");
                    sb2.append(sourceServiceListenerPair.serviceListener);
                    jmDNSHelper2.LogI(castContext2, "JmDNSHelper", StringBuilderCache.release(sb2));
                    ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Stop_Discovery", sourceServiceListenerPair.serviceType);
                    Iterator<JmDNS> it = JmDNSHelper.this.mJmDNSIntfs.iterator();
                    while (it.hasNext()) {
                        it.next().removeServiceListener(sourceServiceListenerPair.serviceType, sourceServiceListenerPair.serviceListener);
                    }
                }
                JmDNSHelper.this.mServiceListenerList.clear();
                JmDNSHelper jmDNSHelper3 = JmDNSHelper.this;
                ContextManager.CastContext castContext3 = this.mCastContext;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("stopDiscovery [Done] size=");
                sb3.append(JmDNSHelper.this.mServiceListenerList.size());
                jmDNSHelper3.LogI(castContext3, "JmDNSHelper", StringBuilderCache.release(sb3));
            } else if (str.startsWith("jmdns_nsd_listener_")) {
                JmDNSHelper jmDNSHelper4 = JmDNSHelper.this;
                ContextManager.CastContext castContext4 = this.mCastContext;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("stopDiscovery [Start] listenerID=");
                sb4.append(this.mServiceType);
                sb4.append(" size=");
                sb4.append(JmDNSHelper.this.mServiceListenerList.size());
                jmDNSHelper4.LogI(castContext4, "JmDNSHelper", StringBuilderCache.release(sb4));
                ListIterator<SourceServiceListenerPair> listIterator = JmDNSHelper.this.mServiceListenerList.listIterator();
                while (listIterator.hasNext()) {
                    SourceServiceListenerPair next = listIterator.next();
                    JmDNSHelper jmDNSHelper5 = JmDNSHelper.this;
                    ContextManager.CastContext castContext5 = this.mCastContext;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("stopDiscovery [Loop] curID=");
                    sb5.append(next.serviceListener.getNsdListener().hashCode());
                    sb5.append(" tarID=");
                    sb5.append(this.mServiceType);
                    jmDNSHelper5.LogI(castContext5, "JmDNSHelper", StringBuilderCache.release(sb5));
                    if (this.mServiceType.contains(String.valueOf(next.serviceListener.getNsdListener().hashCode()))) {
                        JmDNSHelper jmDNSHelper6 = JmDNSHelper.this;
                        ContextManager.CastContext castContext6 = this.mCastContext;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("stopDiscovery [Hit] serviceType=");
                        sb6.append(next.serviceType);
                        sb6.append(" listener=");
                        sb6.append(next.serviceListener);
                        jmDNSHelper6.LogI(castContext6, "JmDNSHelper", StringBuilderCache.release(sb6));
                        ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Stop_Discovery", next.serviceType);
                        Iterator<JmDNS> it2 = JmDNSHelper.this.mJmDNSIntfs.iterator();
                        while (it2.hasNext()) {
                            it2.next().removeServiceListener(next.serviceType, next.serviceListener);
                        }
                        listIterator.remove();
                    }
                }
                JmDNSHelper jmDNSHelper7 = JmDNSHelper.this;
                ContextManager.CastContext castContext7 = this.mCastContext;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("stopDiscovery [Done] listenerID=");
                sb7.append(this.mServiceType);
                sb7.append(" size=");
                sb7.append(JmDNSHelper.this.mServiceListenerList.size());
                jmDNSHelper7.LogI(castContext7, "JmDNSHelper", StringBuilderCache.release(sb7));
            } else {
                JmDNSHelper jmDNSHelper8 = JmDNSHelper.this;
                ContextManager.CastContext castContext8 = this.mCastContext;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("stopDiscovery [Start] serviceType=");
                sb8.append(this.mServiceType);
                sb8.append(" size=");
                sb8.append(JmDNSHelper.this.mServiceListenerList.size());
                jmDNSHelper8.LogI(castContext8, "JmDNSHelper", StringBuilderCache.release(sb8));
                ListIterator<SourceServiceListenerPair> listIterator2 = JmDNSHelper.this.mServiceListenerList.listIterator();
                while (listIterator2.hasNext()) {
                    SourceServiceListenerPair next2 = listIterator2.next();
                    JmDNSHelper jmDNSHelper9 = JmDNSHelper.this;
                    ContextManager.CastContext castContext9 = this.mCastContext;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("stopDiscovery [Loop] curServiceType=");
                    sb9.append(next2.serviceType);
                    sb9.append(" tarServiceType=");
                    sb9.append(this.mServiceType);
                    jmDNSHelper9.LogI(castContext9, "JmDNSHelper", StringBuilderCache.release(sb9));
                    if (TextUtils.equals(this.mServiceType, next2.serviceType)) {
                        JmDNSHelper jmDNSHelper10 = JmDNSHelper.this;
                        ContextManager.CastContext castContext10 = this.mCastContext;
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("stopDiscovery [Hit] serviceType=");
                        sb10.append(next2.serviceType);
                        sb10.append(" listener=");
                        sb10.append(next2.serviceListener);
                        jmDNSHelper10.LogI(castContext10, "JmDNSHelper", StringBuilderCache.release(sb10));
                        ContextManager.getSourceMonitor(this.mCastContext).trackBrowseEvent("jmdns", "Nsd_Stop_Discovery", next2.serviceType);
                        Iterator<JmDNS> it3 = JmDNSHelper.this.mJmDNSIntfs.iterator();
                        while (it3.hasNext()) {
                            it3.next().removeServiceListener(next2.serviceType, next2.serviceListener);
                        }
                        listIterator2.remove();
                    }
                }
                JmDNSHelper jmDNSHelper11 = JmDNSHelper.this;
                ContextManager.CastContext castContext11 = this.mCastContext;
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("stopDiscovery [Done] serviceType=");
                sb11.append(this.mServiceType);
                sb11.append(" size=");
                sb11.append(JmDNSHelper.this.mServiceListenerList.size());
                jmDNSHelper11.LogI(castContext11, "JmDNSHelper", StringBuilderCache.release(sb11));
            }
            if (JmDNSHelper.this.mServiceListenerList.size() == 0) {
                JmDNSHelper.this.LogI(this.mCastContext, "JmDNSHelper", "stopDiscovery [Reset]");
                try {
                    Iterator<JmDNS> it4 = JmDNSHelper.this.mJmDNSIntfs.iterator();
                    while (it4.hasNext()) {
                        it4.next().close();
                    }
                } catch (IOException e) {
                    String str2 = String.format(Locale.SIMPLIFIED_CHINESE, "type:%s, exception:%s", this.mServiceType, Log.getStackTraceString(e));
                    ContextManager.getMonitor(this.mCastContext).sendCustomEvent("jmdns", "Nsd_Service_Stop_Discovery_Failure", str2);
                    NsdListener nsdListener = JmDNSHelper.this.mNsdListener;
                    if (nsdListener != null) {
                        nsdListener.onNsdError(str2, 266244, nsdListener.getClass().getName());
                        JmDNSHelper jmDNSHelper12 = JmDNSHelper.this;
                        ContextManager.CastContext castContext12 = this.mCastContext;
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("onNsdError: errorMessage=");
                        sb12.append(str2);
                        sb12.append(" errorCode=");
                        sb12.append(266244);
                        sb12.append(" errorSource=");
                        sb12.append(JmDNSHelper.this.mNsdListener.getClass().getName());
                        jmDNSHelper12.LogI(castContext12, "JmDNSHelper", StringBuilderCache.release(sb12));
                    }
                }
                JmDNSHelper.this.mJmDNSIntfs.clear();
                JmDNSHelper.this.releaseMulticastLock();
            }
        }

        public StopDiscoveryTask(ContextManager.CastContext castContext, String str) {
            StringBuilder sb;
            String str2;
            this.mCastContext = castContext;
            if (str == null) {
                this.mServiceType = null;
                return;
            }
            if (str.endsWith(".")) {
                sb = StringBuilderCache.get();
                sb.append(str);
                str2 = "local.";
            } else {
                sb = StringBuilderCache.get();
                sb.append(str);
                str2 = ".local.";
            }
            sb.append(str2);
            this.mServiceType = StringBuilderCache.release(sb);
        }
    }

    public class UnregisterTask implements Runnable {
        public CallbackRunnable _d_p;
        public String mServiceType;

        @Override // java.lang.Runnable
        public void run() throws JSONException, IOException {
            StringBuilder sb;
            String str = this.mServiceType;
            String str2 = ".local.";
            if (str == null) {
                JmDNSHelper jmDNSHelper = JmDNSHelper.this;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unregisterService [Start] size=");
                sb2.append(JmDNSHelper.this.mServiceInfoList.size());
                jmDNSHelper.LogI("JmDNSHelper", StringBuilderCache.release(sb2));
                Iterator<JmDNS> it = JmDNSHelper.this.mJmDNSIntfs.iterator();
                while (it.hasNext()) {
                    it.next().unregisterAllServices();
                }
                for (SinkServiceInfoPair sinkServiceInfoPair : JmDNSHelper.this.mServiceInfoList) {
                    NsdService nsdService = new NsdService(sinkServiceInfoPair.serviceInfo.getName(), sinkServiceInfoPair.serviceInfo.getType().replace(".local.", ""), null);
                    ContextManager.getMonitor(null).sendCustomEvent("jmdns", "Nsd_Unregister_Service", nsdService.getType());
                    JmDNSHelper.this.trackMdnsUnregisterEvent("start", "", "");
                    NsdListener nsdListener = sinkServiceInfoPair.nsdListener;
                    if (nsdListener != null) {
                        nsdListener.onNsdUnRegistered(nsdService);
                        JmDNSHelper jmDNSHelper2 = JmDNSHelper.this;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("unregisterService [Loop] onNsdUnRegistered: service=");
                        sb3.append(nsdService);
                        jmDNSHelper2.LogI("JmDNSHelper", StringBuilderCache.release(sb3));
                    }
                    ContextManager.getMonitor(null).sendCustomEvent("jmdns", "Nsd_Service_Unregistered", nsdService.getType());
                    JmDNSHelper.this.trackMdnsUnregisterEvent("success", "", "");
                }
                JmDNSHelper.this.mServiceInfoList.clear();
                JmDNSHelper jmDNSHelper3 = JmDNSHelper.this;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("unregisterService [Done] size=");
                sb4.append(JmDNSHelper.this.mServiceInfoList.size());
                jmDNSHelper3.LogI("JmDNSHelper", StringBuilderCache.release(sb4));
            } else if (str.startsWith("jmdns_nsd_listener_")) {
                JmDNSHelper jmDNSHelper4 = JmDNSHelper.this;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("unregisterService [Start] listenerID=");
                sb5.append(this.mServiceType);
                sb5.append(" size=");
                sb5.append(JmDNSHelper.this.mServiceInfoList.size());
                jmDNSHelper4.LogI("JmDNSHelper", StringBuilderCache.release(sb5));
                ListIterator<SinkServiceInfoPair> listIterator = JmDNSHelper.this.mServiceInfoList.listIterator();
                while (listIterator.hasNext()) {
                    SinkServiceInfoPair next = listIterator.next();
                    JmDNSHelper jmDNSHelper5 = JmDNSHelper.this;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("unregisterService [Loop] curID=");
                    sb6.append(next.nsdListener.hashCode());
                    sb6.append(" tarID=");
                    sb6.append(this.mServiceType);
                    jmDNSHelper5.LogI("JmDNSHelper", StringBuilderCache.release(sb6));
                    if (this.mServiceType.contains(String.valueOf(next.nsdListener.hashCode()))) {
                        ContextManager.getMonitor(null).sendCustomEvent("jmdns", "Nsd_Unregister_Service", next.serviceInfo.getType());
                        JmDNSHelper.this.trackMdnsUnregisterEvent("start", "", "");
                        JmDNSHelper jmDNSHelper6 = JmDNSHelper.this;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("unregisterService [Hit] info=");
                        sb7.append(next);
                        jmDNSHelper6.LogI("JmDNSHelper", StringBuilderCache.release(sb7));
                        next.jmDNS.unregisterService(next.serviceInfo);
                        NsdService nsdService2 = new NsdService(next.serviceInfo.getName(), next.serviceInfo.getType(), null);
                        NsdListener nsdListener2 = next.nsdListener;
                        if (nsdListener2 != null) {
                            nsdListener2.onNsdUnRegistered(nsdService2);
                            JmDNSHelper jmDNSHelper7 = JmDNSHelper.this;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("unregisterService [Hit] onNsdUnRegistered: service=");
                            sb8.append(nsdService2);
                            jmDNSHelper7.LogI("JmDNSHelper", StringBuilderCache.release(sb8));
                        }
                        listIterator.remove();
                        ContextManager.getMonitor(null).sendCustomEvent("jmdns", "Nsd_Service_Unregistered", next.serviceInfo.getType());
                        JmDNSHelper.this.trackMdnsUnregisterEvent("success", "", "");
                    }
                }
                JmDNSHelper jmDNSHelper8 = JmDNSHelper.this;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("unregisterService [Done] listenerID=");
                sb9.append(this.mServiceType);
                sb9.append(" size=");
                sb9.append(JmDNSHelper.this.mServiceInfoList.size());
                jmDNSHelper8.LogI("JmDNSHelper", StringBuilderCache.release(sb9));
            } else {
                if (this.mServiceType.endsWith(".")) {
                    sb = StringBuilderCache.get();
                    sb.append(this.mServiceType);
                    str2 = "local.";
                } else {
                    sb = StringBuilderCache.get();
                    sb.append(this.mServiceType);
                }
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                JmDNSHelper jmDNSHelper9 = JmDNSHelper.this;
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("unregisterService [Start] formatServiceType=");
                sb10.append(strRelease);
                sb10.append(" size=");
                sb10.append(JmDNSHelper.this.mServiceInfoList.size());
                jmDNSHelper9.LogI("JmDNSHelper", StringBuilderCache.release(sb10));
                ContextManager.getMonitor(null).sendCustomEvent("jmdns", "Nsd_Unregister_Service", this.mServiceType);
                JmDNSHelper.this.trackMdnsUnregisterEvent("start", "", "");
                ListIterator<SinkServiceInfoPair> listIterator2 = JmDNSHelper.this.mServiceInfoList.listIterator();
                while (listIterator2.hasNext()) {
                    SinkServiceInfoPair next2 = listIterator2.next();
                    JmDNSHelper jmDNSHelper10 = JmDNSHelper.this;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("unregisterService [Loop] curServiceType=");
                    sb11.append(next2.serviceInfo.getType());
                    sb11.append(" tarServiceType=");
                    sb11.append(this.mServiceType);
                    jmDNSHelper10.LogI("JmDNSHelper", StringBuilderCache.release(sb11));
                    if (TextUtils.equals(strRelease, next2.serviceInfo.getType())) {
                        JmDNSHelper jmDNSHelper11 = JmDNSHelper.this;
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("unregisterService [Hit] info=");
                        sb12.append(next2);
                        jmDNSHelper11.LogI("JmDNSHelper", StringBuilderCache.release(sb12));
                        next2.jmDNS.unregisterService(next2.serviceInfo);
                        NsdService nsdService3 = new NsdService(next2.serviceInfo.getName(), this.mServiceType, null);
                        NsdListener nsdListener3 = next2.nsdListener;
                        if (nsdListener3 != null) {
                            nsdListener3.onNsdUnRegistered(nsdService3);
                            JmDNSHelper jmDNSHelper12 = JmDNSHelper.this;
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append("unregisterService [Hit] onNsdUnRegistered: service=");
                            sb13.append(nsdService3);
                            jmDNSHelper12.LogI("JmDNSHelper", StringBuilderCache.release(sb13));
                        }
                        listIterator2.remove();
                    }
                }
                ContextManager.getMonitor(null).sendCustomEvent("jmdns", "Nsd_Service_Unregistered", this.mServiceType);
                JmDNSHelper.this.trackMdnsUnregisterEvent("success", "", "");
                JmDNSHelper jmDNSHelper13 = JmDNSHelper.this;
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append("unregisterService [Done] formatServiceType=");
                sb14.append(strRelease);
                sb14.append(" size=");
                sb14.append(JmDNSHelper.this.mServiceInfoList.size());
                jmDNSHelper13.LogI("JmDNSHelper", StringBuilderCache.release(sb14));
            }
            if (JmDNSHelper.this.mServiceInfoList.size() == 0) {
                JmDNSHelper.this.LogI("JmDNSHelper", "unregisterService [Reset]");
                try {
                    Iterator<JmDNS> it2 = JmDNSHelper.this.mJmDNSIntfs.iterator();
                    while (it2.hasNext()) {
                        it2.next().close();
                    }
                } catch (IOException e) {
                    String str3 = String.format(Locale.SIMPLIFIED_CHINESE, "type:%s, exception:%s", this.mServiceType, Log.getStackTraceString(e));
                    ContextManager.getMonitor(null).sendCustomEvent("jmdns", "Nsd_Service_Unregister_Failure", str3);
                    JmDNSHelper.this.trackMdnsUnregisterEvent("failure", String.valueOf(32), e.toString());
                    NsdListener nsdListener4 = JmDNSHelper.this.mNsdListener;
                    if (nsdListener4 != null) {
                        nsdListener4.onNsdError(str3, 266243, nsdListener4.getClass().getName());
                        JmDNSHelper jmDNSHelper14 = JmDNSHelper.this;
                        StringBuilder sb15 = StringBuilderCache.get();
                        sb15.append("onNsdError: errorMessage=");
                        sb15.append(str3);
                        sb15.append(" errorCode=");
                        sb15.append(266243);
                        sb15.append(" errorSource=");
                        sb15.append(JmDNSHelper.this.mNsdListener.getClass().getName());
                        jmDNSHelper14.LogI("JmDNSHelper", StringBuilderCache.release(sb15));
                    }
                }
                JmDNSHelper.this.mJmDNSIntfs.clear();
                JmDNSHelper.this.releaseMulticastLock();
            }
        }

        public UnregisterTask(String str) {
            this.mServiceType = str;
        }
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void setDiscoveryTimeout(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDiscoveryTimeout seconds=");
        sb.append(i);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void setLogEnabled(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLogEnabled enableLog=");
        sb.append(z);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        this.mEnableLog = z;
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void setNsdListener(NsdListener nsdListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNsdListener listener=");
        sb.append(nsdListener);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        this.mNsdListener = nsdListener;
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void unregisterService(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterService serviceType=");
        sb.append(str);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        mExecutor.execute(new UnregisterTask(str));
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void stopDiscovery(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopDiscovery serviceType=");
        sb.append(str);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        mExecutor.execute(new StopDiscoveryTask(null, str));
    }

    public static class SourceServiceListenerPair {
        public boolean isServiceFound;
        public JmDNSServiceListener serviceListener;
        public String serviceType;

        public SourceServiceListenerPair(String str, JmDNSServiceListener jmDNSServiceListener) {
            this.serviceType = str;
            this.serviceListener = jmDNSServiceListener;
        }
    }

    public void LogI(String str, String str2) {
        LogI(null, str, str2);
    }

    private void LogD(String str, String str2) {
        if (!this.mEnableLog) {
            return;
        }
        ContextManager.getLogger(null).d(str, str2);
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public void stopDiscovery(ContextManager.CastContext castContext, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopDiscovery castContext=");
        sb.append(castContext);
        sb.append(" serviceType=");
        sb.append(str);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        mExecutor.execute(new StopDiscoveryTask(castContext, str));
    }

    public void updateCacheMap(long j, ServiceEvent serviceEvent) {
        if (!this.mCacheService) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCacheMap...timestamp=");
        sb.append(j);
        sb.append(" eventName=");
        sb.append(serviceEvent.getName());
        sb.append(" eventType=");
        sb.append(serviceEvent.getType());
        sb.append(" eventName=");
        sb.append(serviceEvent.getInfo().getName());
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        for (ResolvedCache resolvedCache : this.mResolvedCacheList) {
            if (cacheEqual(resolvedCache, serviceEvent)) {
                LogI("JmDNSHelper", "updateCacheMap...HIT");
                resolvedCache.mResolvedTime = System.currentTimeMillis();
                resolvedCache.mServiceEvent = serviceEvent;
                return;
            }
        }
        LogI("JmDNSHelper", "updateCacheMap...NEW");
        this.mResolvedCacheList.add(new ResolvedCache(System.currentTimeMillis(), serviceEvent));
    }

    private boolean cacheEqual(ResolvedCache resolvedCache, ServiceEvent serviceEvent) {
        String str;
        String str2 = "";
        if (resolvedCache.mServiceEvent.getInfo().getHostAddresses().length <= 0) {
            str = "";
        } else {
            str = resolvedCache.mServiceEvent.getInfo().getHostAddresses()[0];
        }
        if (serviceEvent.getInfo().getHostAddresses().length > 0) {
            str2 = serviceEvent.getInfo().getHostAddresses()[0];
        }
        int port = resolvedCache.mServiceEvent.getInfo().getPort();
        int port2 = serviceEvent.getInfo().getPort();
        String type = resolvedCache.mServiceEvent.getType();
        String type2 = serviceEvent.getType();
        String name = resolvedCache.mServiceEvent.getName();
        String name2 = serviceEvent.getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cache IP=");
        sb.append(str);
        sb.append(" Port=");
        sb.append(port);
        sb.append(" Type=");
        sb.append(type);
        sb.append(" Name=");
        sb.append(name);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("event IP=");
        sb2.append(str2);
        sb2.append(" Port=");
        sb2.append(port2);
        sb2.append(" Type=");
        sb2.append(type2);
        sb2.append(" Name=");
        sb2.append(name2);
        LogI("JmDNSHelper", StringBuilderCache.release(sb2));
        if (!TextUtils.equals(str, str2) || port != port2 || !TextUtils.equals(type, type2) || !TextUtils.equals(name, name2)) {
            return false;
        }
        return true;
    }

    public void recoverCacheMap(JmDNSServiceListener jmDNSServiceListener, String str) throws JSONException {
        if (!this.mCacheService) {
            return;
        }
        LogI("JmDNSHelper", "recoverCacheMap...");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<ResolvedCache> it = this.mResolvedCacheList.iterator();
        while (it.hasNext()) {
            ResolvedCache next = it.next();
            if (TextUtils.equals(str, next.mServiceEvent.getType())) {
                if (jCurrentTimeMillis - 120000 > next.mResolvedTime) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recoverCacheMap...expired...cacheName=");
                    sb.append(next.mServiceEvent.getName());
                    sb.append(" cacheType=");
                    sb.append(next.mServiceEvent.getType());
                    LogI("JmDNSHelper", StringBuilderCache.release(sb));
                    it.remove();
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("recoverCacheMap...recover...cacheName=");
                    sb2.append(next.mServiceEvent.getName());
                    sb2.append(" cacheType=");
                    sb2.append(next.mServiceEvent.getType());
                    LogI("JmDNSHelper", StringBuilderCache.release(sb2));
                    jmDNSServiceListener.serviceRecovered(next.mServiceEvent);
                }
            }
        }
    }

    public class ResolvedCache {
        public long mResolvedTime;
        public ServiceEvent mServiceEvent;

        public ResolvedCache(long j, ServiceEvent serviceEvent) {
            this.mResolvedTime = j;
            this.mServiceEvent = serviceEvent;
        }
    }

    public static class SinkServiceInfoPair {
        public JmDNS jmDNS;
        public NsdListener nsdListener;
        public ServiceInfo serviceInfo;

        public SinkServiceInfoPair(ServiceInfo serviceInfo, NsdListener nsdListener, JmDNS jmDNS) {
            this.serviceInfo = serviceInfo;
            this.nsdListener = nsdListener;
            this.jmDNS = jmDNS;
        }
    }

    public void LogI(ContextManager.CastContext castContext, String str, String str2) {
        if (!this.mEnableLog) {
            return;
        }
        ContextManager.getLogger(castContext).i(str, str2);
    }

    public void trackMdnsRegisterEvent(String str, String str2, String str3) throws JSONException {
        TeaEventTrack teaEventTrack = this.mTeaEventTrack;
        if (teaEventTrack != null) {
            teaEventTrack.trackMdnsRegisterEvent(str, "jmdns", str2, str3);
        }
    }

    public void trackMdnsUnregisterEvent(String str, String str2, String str3) throws JSONException {
        TeaEventTrack teaEventTrack = this.mTeaEventTrack;
        if (teaEventTrack != null) {
            teaEventTrack.trackMdnsUnregisterEvent(str, "jmdns", str2, str3);
        }
    }

    public static JmDNSHelper getInstance(Context context, NsdListener nsdListener, String str) {
        if (mInstance == null) {
            synchronized (JmDNSHelper.class) {
                if (mInstance == null) {
                    mInstance = new JmDNSHelper(context, nsdListener, str);
                }
            }
        }
        return mInstance;
    }

    public JmDNSHelper(Context context, NsdListener nsdListener, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Constructor nsdListener=");
        sb.append(nsdListener);
        sb.append(" linkName=");
        sb.append(str);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        this.mNsdListener = nsdListener;
        this.mContext = context.getApplicationContext();
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(null);
        initMultiWifiLock();
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public String startDiscovery(String str, String str2, NsdListener nsdListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startDiscovery serviceType=");
        sb.append(str);
        sb.append(" serviceName=");
        sb.append(str2);
        sb.append(" listener=");
        sb.append(nsdListener);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        mExecutor.execute(new DiscoveryTask(null, str2, str, nsdListener));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("jmdns_nsd_listener_");
        sb2.append(nsdListener.hashCode());
        return StringBuilderCache.release(sb2);
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public String startDiscovery(ContextManager.CastContext castContext, String str, String str2, NsdListener nsdListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startDiscovery castContext=");
        sb.append(castContext);
        sb.append(" serviceType=");
        sb.append(str);
        sb.append(" serviceName=");
        sb.append(str2);
        sb.append(" listener=");
        sb.append(nsdListener);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        mExecutor.execute(new DiscoveryTask(castContext, str2, str, nsdListener));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("jmdns_nsd_listener_");
        sb2.append(nsdListener.hashCode());
        return StringBuilderCache.release(sb2);
    }

    @Override // com.ss.cast.discovery.mdns.INsdHelper
    public String registerService(String str, String str2, int i, Map<String, String> map, NsdListener nsdListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerService serviceName=");
        sb.append(str);
        sb.append("  serviceType=");
        sb.append(str2);
        sb.append("  port=");
        sb.append(i);
        sb.append("  listener=");
        sb.append(nsdListener);
        LogI("JmDNSHelper", StringBuilderCache.release(sb));
        mExecutor.execute(new RegisterTask(str, str2, i, map, nsdListener));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("jmdns_nsd_listener_");
        sb2.append(nsdListener.hashCode());
        return StringBuilderCache.release(sb2);
    }
}
