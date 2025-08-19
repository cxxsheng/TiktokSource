package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareMobExtKt;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0LH3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LH3 extends C0LGZ {
    public final Set<String> LIZ = new LinkedHashSet();
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;

    @Override // X.C0LGZ, X.InterfaceC544500LGz
    public final void LJFF(OpenShareResult shareResult) {
        Intrinsics.checkNotNullParameter(shareResult, "shareResult");
        LJIIJJI(shareResult);
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        C0LI6.LIZ(shareResult.LJ.LJ(), shareResult.LIZ, shareResult.LIZIZ);
    }

    @Override // X.C0LGZ, X.InterfaceC544500LGz
    public final void LIZIZ(OpenShareResult shareResult) throws JSONException {
        Intrinsics.checkNotNullParameter(shareResult, "shareResult");
        LJIIJJI(shareResult);
        C0LI7 c0li7LJ = shareResult.LJ.LJ();
        if (c0li7LJ != null) {
            c0li7LJ.LIZ("douyin_call_other_back");
        }
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        C0LI6.LIZ(shareResult.LJ.LJ(), shareResult.LIZ, shareResult.LIZIZ);
    }

    @Override // X.C0LGZ, X.InterfaceC544500LGz
    public final void LIZJ(ShareDataWrapService wrapService) throws JSONException {
        Intrinsics.checkNotNullParameter(wrapService, "wrapService");
        ShareContext shareContextLJII = wrapService.LIZIZ.LJII();
        C0LGG c0lgg = wrapService.LIZIZ.LJIL;
        if (!this.LIZ.contains("middle") && !this.LIZJ && shareContextLJII != null) {
            this.LIZJ = true;
            new ShareCallbackMob(shareContextLJII, c0lgg).LIZJ();
        }
        C0LI7 c0li7LJ = wrapService.LIZIZ.LJIL.LJ();
        if (c0li7LJ != null) {
            c0li7LJ.LIZ("douyin_call_other");
        }
        ShareContext shareContextLJII2 = wrapService.LIZIZ.LJII();
        if (shareContextLJII2 != null) {
            shareContextLJII2.openShareExtra = wrapService.LIZIZ.LJIL.LJIJ();
        }
    }

    public final void LJIIJJI(OpenShareResult openShareResult) {
        ShareContext shareContext;
        ShareCallbackMob.ShareResult shareResult;
        Intrinsics.checkNotNullParameter(openShareResult, "openShareResult");
        if (!this.LIZ.contains("end") && !this.LIZLLL && (shareContext = openShareResult.LIZLLL) != null) {
            this.LIZLLL = true;
            int i = openShareResult.LIZ;
            if (i != 20000) {
                if (i != 20004 && i != 20013) {
                    if (i != 20015) {
                        if (openShareResult.LIZJ == 0) {
                            shareResult = ShareCallbackMob.ShareResult.OTHER;
                        } else {
                            shareResult = ShareCallbackMob.ShareResult.PUBLISHING_FAILED;
                        }
                    } else {
                        shareResult = ShareCallbackMob.ShareResult.SAVED_DRAFT;
                    }
                } else {
                    shareResult = ShareCallbackMob.ShareResult.USER_CANCEL;
                }
            } else {
                shareResult = ShareCallbackMob.ShareResult.PUBLISH_SUCCESS;
            }
            ShareCallbackMob shareCallbackMob = new ShareCallbackMob(shareContext, openShareResult.LJ);
            List<String> list = Utils.LIZ;
            shareCallbackMob.LIZ(shareResult, Utils.LJFF(openShareResult.LIZ), Integer.valueOf(openShareResult.LIZ), openShareResult.LIZIZ, false, openShareResult.LIZJ);
        }
    }

    @Override // X.C0LGZ, X.InterfaceC544500LGz
    public final void LJIIIIZZ(C0LFF shareData) throws JSONException {
        C0LI7 c0li7LJ;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        ShareContext shareContextLJII = shareData.LJII();
        C0LGG c0lgg = shareData.LJIL;
        if (!this.LIZ.contains("start") && !this.LIZIZ && shareContextLJII != null) {
            this.LIZIZ = true;
            new ShareCallbackMob(shareContextLJII, c0lgg).LIZLLL(null);
        }
        if (shareData.LJIL.LJ() == null) {
            shareData.LJIL.LJIILIIL(new C0LI7());
        }
        C0LI7 c0li7LJ2 = shareData.LJIL.LJ();
        if ((c0li7LJ2 == null || !c0li7LJ2.LIZJ("action_id")) && (c0li7LJ = shareData.LJIL.LJ()) != null) {
            c0li7LJ.LJI("action_id", shareData.LIZLLL());
        }
        if ((shareData.LJIJJLI & 15) == 2) {
            str = "record";
        } else {
            str = "share";
        }
        int iLIZIZ = shareData.LIZIZ();
        if (iLIZIZ != 4096) {
            if (iLIZIZ != 8192) {
                if (iLIZIZ != 12288) {
                    if (iLIZIZ != 16384) {
                        str2 = "";
                    } else {
                        str2 = "jsb";
                    }
                } else {
                    str2 = "schema";
                }
            } else {
                str2 = "sdk";
            }
        } else {
            str2 = "system";
        }
        C0LI7 c0li7LJ3 = shareData.LJIL.LJ();
        if (c0li7LJ3 != null) {
            c0li7LJ3.LJI("open_share_from", shareData.LJIIIZ().getType());
        }
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        C0LI6.LIZIZ(shareData.LJIL.LJ(), shareData.LIZLLL, shareData.LJ, str, str2, shareData.LIZLLL());
    }

    @Override // X.C0LGZ, X.InterfaceC544500LGz
    public final void LJ(Activity activity, OpenShareResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LJIIJJI(result);
    }

    @Override // X.C0LGZ, X.InterfaceC544500LGz
    public final void LIZ(C0LFF shareData, String stageName) throws JSONException {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stageName);
        sb.append("_end");
        LJIIJ(shareData, StringBuilderCache.release(sb));
    }

    public static void LJIIJ(C0LFF c0lff, String str) throws JSONException {
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        ShareContext shareContextLJII = c0lff.LJII();
        if (shareContextLJII != null) {
            ShareMobExtKt.LIZ(shareContextLJII, eventJsonBuilder, c0lff.LJIL);
        }
        C0LI7 c0li7LJ = c0lff.LJIL.LJ();
        if (c0li7LJ != null) {
            c0li7LJ.LJ(eventJsonBuilder.build());
        }
        C0LI7 c0li7LJ2 = c0lff.LJIL.LJ();
        if (c0li7LJ2 != null) {
            c0li7LJ2.LIZ(str);
        }
    }

    @Override // X.C0LGZ, X.InterfaceC544500LGz
    public final void LIZLLL(C0LFF shareData, String stageName, StageType type) throws JSONException {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stageName);
        sb.append("_start");
        LJIIJ(shareData, StringBuilderCache.release(sb));
    }
}
