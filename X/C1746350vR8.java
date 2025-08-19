package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vR8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746350vR8 extends C1745190vPG {
    public static final C1746350vR8 LJFF;

    static {
        C1746350vR8 c1746350vR8 = new C1746350vR8();
        LJFF = c1746350vR8;
        c1746350vR8.LJ = "audioemoji_download_thread";
    }

    public final void LIZIZ(final UrlModel urlModel, final String str, final String savePath, final String str2, String source, final C1751180vYv c1751180vYv) {
        Object objFirstOrNull;
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(source, "source");
        if (urlModel != null && str2 != null) {
            List<String> urlList = urlModel.getUrlList();
            if (urlList != null && CollectionsKt___CollectionsKt.firstOrNull((List) urlList) != null) {
                if (this.LIZJ != null) {
                    if (str == null) {
                        List<String> urlList2 = urlModel.getUrlList();
                        if (urlList2 == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2)) == null) {
                            objFirstOrNull = "";
                        }
                    } else {
                        objFirstOrNull = str;
                    }
                    if (this.LIZJ.containsKey(objFirstOrNull)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("download but already download, resUrl=");
                        sb.append(urlModel);
                        sb.append(", source=");
                        sb.append(source);
                        IMLog.i(StringBuilderCache.release(sb));
                        return;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download start,source=");
                sb2.append(source);
                sb2.append(",resUrl=");
                sb2.append(urlModel);
                sb2.append(",filename=");
                sb2.append(str2);
                IMLog.i(StringBuilderCache.release(sb2));
                AbstractC1746400vRD abstractC1746400vRD = new AbstractC1746400vRD(urlModel, str, savePath, str2) { // from class: X.0vRC
                    public static final /* synthetic */ int n = 0;
                    public CallbackRunnable _d_p;
                    public final String l;

                    /* renamed from: m, reason: collision with root package name */
                    public final String f3723m;

                    @Override // X.AbstractC1746400vRD
                    public final String LJIJJLI() {
                        return this.l;
                    }

                    @Override // X.AbstractC1746400vRD
                    public final String LJJI(String str3) {
                        return this.f3723m;
                    }

                    @Override // X.AbstractC1746400vRD
                    public final boolean LJIILJJIL(String str3) {
                        return C1900090zR6.LIZ(str3);
                    }

                    @Override // X.AbstractC1746400vRD
                    public final String LJIJJ(String str3) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str3);
                        sb3.append('/');
                        sb3.append(this.f3723m);
                        return StringBuilderCache.release(sb3);
                    }

                    {
                        List<String> urlList3;
                        Intrinsics.checkNotNullParameter(urlModel, "resUrl");
                        Intrinsics.checkNotNullParameter(savePath, "destPath");
                        Intrinsics.checkNotNullParameter(str2, "fileName");
                        this.l = savePath;
                        this.f3723m = str2;
                        this.e = urlModel;
                        if (str == null && ((urlList3 = urlModel.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3)) == null)) {
                            str = "";
                        }
                        this.a = str;
                        this.i = 120000L;
                    }
                };
                abstractC1746400vRD.LJJIFFI(new InterfaceC1746370vRA() { // from class: X.0vR9
                    @Override // X.InterfaceC1746370vRA
                    public final void LIZIZ(double d) {
                        InterfaceC1746370vRA interfaceC1746370vRA = c1751180vYv;
                        if (interfaceC1746370vRA != null) {
                            interfaceC1746370vRA.LIZIZ(d);
                        }
                    }

                    @Override // X.InterfaceC1746370vRA
                    public final void LIZJ(C558620Lon c558620Lon) {
                        InterfaceC1746370vRA interfaceC1746370vRA = c1751180vYv;
                        if (interfaceC1746370vRA != null) {
                            interfaceC1746370vRA.LIZJ(c558620Lon);
                        }
                    }

                    @Override // X.InterfaceC1746370vRA
                    public final void onSuccess(String str3, UrlModel urlModel2) {
                        InterfaceC1746370vRA interfaceC1746370vRA = c1751180vYv;
                        if (interfaceC1746370vRA != null) {
                            interfaceC1746370vRA.onSuccess(str3, urlModel2);
                        }
                    }
                });
                try {
                    LIZ(abstractC1746400vRD);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.aud57.aud58", "dow", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                    return;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("url is null, resUrl=");
            sb3.append(urlModel);
            IMLog.LIZJ(StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("resUrl=");
        sb4.append(urlModel);
        sb4.append(", fileName=");
        sb4.append(str2);
        sb4.append("   is null return");
        IMLog.LIZJ(StringBuilderCache.release(sb4));
    }
}
