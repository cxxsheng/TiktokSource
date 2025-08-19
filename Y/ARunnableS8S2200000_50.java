package Y;

import X.C1G1A;
import X.C1G1G;
import X.C1GB4;
import X.C1GBA;
import X.C1GBB;
import X.C1GBK;
import X.C2332191GAs;
import X.C2332211GAu;
import X.InterfaceC1508420pFN;
import X.InterfaceC1526160phz;
import android.net.Uri;
import com.byted.mgl.merge.service.api.aweme.AwemeHomePageCaptionListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.utils.DefaultResourceLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.aweme.BdpAwemeServiceImpl;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes47.dex */
public class ARunnableS8S2200000_50 implements Runnable {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS8S2200000_50 aRunnableS8S2200000_50) {
        BdpAwemeServiceImpl bdpAwemeServiceImpl = (BdpAwemeServiceImpl) aRunnableS8S2200000_50.l2;
        String str = aRunnableS8S2200000_50.s0;
        String str2 = aRunnableS8S2200000_50.s1;
        final AwemeHomePageCaptionListener awemeHomePageCaptionListener = (AwemeHomePageCaptionListener) aRunnableS8S2200000_50.l3;
        bdpAwemeServiceImpl.getClass();
        HomeSideBarServiceProxy.INSTANCE.tryShowMiniGameEntranceBubble(str, str2, new IHomePageBubbleListener() { // from class: X.1FQr
            @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
            public final void onClick() {
            }

            @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
            public final void onDismiss() {
            }

            @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
            public final void onResult(int i) {
                if (i == 0) {
                    awemeHomePageCaptionListener.success();
                } else {
                    awemeHomePageCaptionListener.fail(Integer.valueOf(i), "");
                }
            }
        });
    }

    public static final void run$1(ARunnableS8S2200000_50 aRunnableS8S2200000_50) {
        C1G1A c1g1aCreate;
        String strCreate;
        String str = aRunnableS8S2200000_50.s0;
        final C2332211GAu c2332211GAu = (C2332211GAu) aRunnableS8S2200000_50.l2;
        String str2 = aRunnableS8S2200000_50.s1;
        Object obj = aRunnableS8S2200000_50.l3;
        final Uri uri = Uri.parse(str);
        if (C2332191GAs.LIZLLL(uri)) {
            c2332211GAu.getClass();
            C1GBA c1gbaLIZIZ = C1GB4.LIZ.LIZIZ(str2);
            C1G1G<C1G1A> c1g1g = c1gbaLIZIZ.LIZJ;
            if (c1g1g == null) {
                c1g1g = C1GBB.LIZLLL;
            }
            if (c1g1g != null) {
                try {
                    c1g1aCreate = c1g1g.create(obj);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.HtmlWarmupTask", "st", "java/lang/Throwable", ProfileManager.VERSION);
                    C1GBK.LIZJ("[Runtime] create ResourceLoader error:", th);
                }
            } else {
                c1g1aCreate = null;
            }
            DefaultResourceLoader defaultResourceLoader = new DefaultResourceLoader(c1g1aCreate);
            C1G1G<String> c1g1g2 = c1gbaLIZIZ.LIZIZ;
            if (c1g1g2 != null) {
                try {
                    strCreate = c1g1g2.create(obj);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.pi.co.ru.HtmlWarmupTask", "st", "java/lang/Throwable", ProfileManager.VERSION);
                    C1GBK.LIZJ("[Runtime] create custom UserAgent error:", th2);
                }
                if (strCreate == null) {
                    strCreate = "";
                }
            } else {
                strCreate = "";
            }
            final HashMap map = new HashMap();
            map.put("User-Agent", strCreate);
            c2332211GAu.LJ = defaultResourceLoader.LIZIZ(new InterfaceC1508420pFN() { // from class: X.1GAw
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj2) {
                    C2332211GAu c2332211GAu2 = c2332211GAu;
                    C0WAR c0war = (C0WAR) obj2;
                    synchronized (c2332211GAu2) {
                        InterfaceC1508420pFN<C0WAR> interfaceC1508420pFN = c2332211GAu2.LIZJ;
                        if (interfaceC1508420pFN != null) {
                            interfaceC1508420pFN.accept(c0war);
                        } else {
                            c2332211GAu2.LIZ = c0war;
                        }
                    }
                }
            }, new InterfaceC1508420pFN() { // from class: X.1GAx
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj2) {
                    C2332211GAu c2332211GAu2 = c2332211GAu;
                    Throwable th3 = (Throwable) obj2;
                    synchronized (c2332211GAu2) {
                        InterfaceC1508420pFN<Throwable> interfaceC1508420pFN = c2332211GAu2.LIZLLL;
                        if (interfaceC1508420pFN != null) {
                            interfaceC1508420pFN.accept(th3);
                        } else {
                            c2332211GAu2.LIZIZ = th3;
                        }
                    }
                }
            }, new InterfaceC1526160phz() { // from class: X.0W9h
                @Override // X.InterfaceC1526160phz
                public final /* synthetic */ Map getOptions() {
                    return null;
                }

                @Override // X.InterfaceC1526160phz
                public final /* synthetic */ boolean isForMainFrame() {
                    return false;
                }

                @Override // X.InterfaceC1526160phz
                public final Map<String, String> getRequestHeaders() {
                    return map;
                }

                @Override // X.InterfaceC1526160phz
                public final Uri getUrl() {
                    return uri;
                }
            }, LoadFrom.Auto);
        }
    }

    public ARunnableS8S2200000_50(Object obj, String str, String str2, Object obj2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = obj2;
    }
}
