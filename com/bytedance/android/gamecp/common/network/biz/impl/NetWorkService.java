package com.bytedance.android.gamecp.common.network.biz.impl;

import X.C07WH;
import X.C12CK;
import X.C12CM;
import X.C12CP;
import X.C19723311zQ;
import X.C19723411zR;
import X.C19776412Jb;
import X.C21248617yr;
import X.InterfaceC19776912Jg;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.network.biz.impl.utils.RetrofitProvider;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.network.NameValuePair;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes35.dex */
public final class NetWorkService implements C12CP {
    public final Map<Class, IProtoDecoder> a = new ConcurrentHashMap();
    public final C19723311zQ b;

    @Override // X.C12CM
    public final String getHostDomain() {
        return getHostNetwork().getHostDomain();
    }

    public final C12CM getHostNetwork() {
        GameCPLogger.LJ("NetWorkService", "mIHostNetwork not inject, so use HostProxy getHostNetwork()");
        return HostProxy.getHostService().getHostNetwork();
    }

    public NetWorkService() {
        GameCPLogger.LIZJ("NetWorkService", "NetWorkService create");
        C12CK.LIZLLL = new RetrofitProvider();
        GameCPLogger.LIZJ("GamecpClient", "setRetrofitProvider");
        new RetrofitProvider();
        GameCPLogger.LIZJ("GamecpPreloadClient", "setRetrofitProvider");
        this.b = new C19723311zQ();
    }

    /* loaded from: classes25.dex */
    public static class ModelXDecoderImpl<T> implements IProtoDecoder<T> {
        public final Constructor<T> constructor;

        public ModelXDecoderImpl(Constructor<T> constructor) {
            this.constructor = constructor;
        }

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public T decode(ProtoReader protoReader) {
            return this.constructor.newInstance(protoReader);
        }
    }

    @Override // X.C12CP
    public final <T> IProtoDecoder<T> getProtoDecoder(Class<T> cls) {
        IProtoDecoder<T> iProtoDecoder = (IProtoDecoder) ((ConcurrentHashMap) this.a).get(cls);
        if (iProtoDecoder != null) {
            return iProtoDecoder;
        }
        if (!GameCpTargetUtils.isSaaS() && C21248617yr.LIZ(cls)) {
            FlexModelDecoderImpl flexModelDecoderImpl = new FlexModelDecoderImpl(cls);
            ((ConcurrentHashMap) this.a).put(cls, flexModelDecoderImpl);
            return flexModelDecoderImpl;
        }
        if (C07WH.class.isAssignableFrom(cls)) {
            try {
                ModelXDecoderImpl modelXDecoderImpl = new ModelXDecoderImpl(cls.getConstructor(ProtoReader.class));
                ((ConcurrentHashMap) this.a).put(cls, modelXDecoderImpl);
                return modelXDecoderImpl;
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.NetWorkService", "trlomodxpro15con32", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        return null;
    }

    @Override // X.C12CM
    public final InterfaceC19776912Jg<C19776412Jb> get(String str, List<NameValuePair> list) throws UnsupportedEncodingException {
        C19723311zQ c19723311zQ = this.b;
        if (c19723311zQ != null) {
            C19723411zR c19723411zR = new C19723411zR(str, list);
            c19723311zQ.LIZ(c19723411zR);
            return getHostNetwork().get(c19723411zR.LIZ, list);
        }
        return getHostNetwork().get(str, list);
    }

    @Override // X.C12CM
    public final InterfaceC19776912Jg<C19776412Jb> post(String str, List<NameValuePair> list, String str2, byte[] bArr) throws UnsupportedEncodingException {
        C19723311zQ c19723311zQ = this.b;
        if (c19723311zQ != null) {
            C19723411zR c19723411zR = new C19723411zR(str, list);
            c19723311zQ.LIZ(c19723411zR);
            return getHostNetwork().post(c19723411zR.LIZ, list, str2, bArr);
        }
        return getHostNetwork().post(str, list, str2, bArr);
    }

    @Override // X.C12CM
    public final InterfaceC19776912Jg<C19776412Jb> uploadFile(int i, String str, List<NameValuePair> list, String str2, byte[] bArr, long j, String str3) throws UnsupportedEncodingException {
        C19723311zQ c19723311zQ = this.b;
        if (c19723311zQ != null) {
            C19723411zR c19723411zR = new C19723411zR(str, list);
            c19723311zQ.LIZ(c19723411zR);
            return getHostNetwork().uploadFile(i, c19723411zR.LIZ, list, str2, bArr, j, str3);
        }
        return getHostNetwork().uploadFile(i, str, list, str2, bArr, j, str3);
    }
}
