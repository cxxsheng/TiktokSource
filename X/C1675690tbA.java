package X;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.forward.entrance.ShareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1;
import com.ss.android.ugc.aweme.forward.holder.BarrageForwardVideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.services.share_story.tasks.ShareStoryFlowsKt;
import com.ss.ugc.aweme.LynxCardStruct;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.Flow;
import org.json.JSONObject;

/* renamed from: X.0tbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675690tbA implements InterfaceC1673860tYD {
    public static final C1675690tbA LIZ = new C1675690tbA();
    public static final HashSet<String> LIZIZ = new HashSet<>();

    @Override // X.InterfaceC1673860tYD
    public final BarrageForwardVideoViewHolderTypeConfig LIZ() {
        return new BarrageForwardVideoViewHolderTypeConfig();
    }

    @Override // X.InterfaceC1673860tYD
    public final String LIZJ() {
        return ABManager.getInstance().getStringValue(true, "lynx_share_default_url", 31744, "aweme%3A%2F%2Fhunter_lynxview%2F%3Furl%3Dhttps%253A%252F%252Flf-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Fgrowth%252Fluckycat%252Flynx%252Fies_feed_share%252Ffeed_share%252Ftemplate.js");
    }

    @Override // X.InterfaceC1673860tYD
    public final boolean LIZIZ(Object view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view instanceof C1675610tb2;
    }

    @Override // X.InterfaceC1673860tYD
    public final C1675610tb2 LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1675610tb2(context);
    }

    @Override // X.InterfaceC1673860tYD
    public final boolean LJ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (C1093580eSH.LIZIZ.getCommonService().LIZIZ(aweme)) {
            return true;
        }
        return LJIIJJI(aweme);
    }

    @Override // X.InterfaceC1673860tYD
    public final boolean LJI(Aweme aweme) {
        if (!LJ(aweme)) {
            return false;
        }
        if ((aweme == null || aweme.isNewShare != 2 || aweme.sharePostOriginItem == null) && !C1093580eSH.LIZIZ.getCommonService().LIZIZ(aweme)) {
            return false;
        }
        return true;
    }

    public static final int LJIIJ(String str) throws NumberFormatException {
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "#", "", false, 4, (Object) null);
        String strSubstring = strReplace$default.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        CharsKt.checkRadix(16);
        int i = Integer.parseInt(strSubstring, 16);
        String strSubstring2 = strReplace$default.substring(2, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        CharsKt.checkRadix(16);
        int i2 = Integer.parseInt(strSubstring2, 16);
        String strSubstring3 = strReplace$default.substring(4, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        CharsKt.checkRadix(16);
        int i3 = Integer.parseInt(strSubstring3, 16);
        String strSubstring4 = strReplace$default.substring(6, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        CharsKt.checkRadix(16);
        return Color.argb(Integer.parseInt(strSubstring4, 16), i, i2, i3);
    }

    public static boolean LJIIJJI(Aweme aweme) {
        String aid;
        Boolean boolValueOf;
        LynxCardStruct lynxCardStruct;
        LynxCardStruct lynxCardStruct2;
        LynxCardStruct lynxCardStruct3;
        LynxCardStruct lynxCardStruct4;
        if (aweme != null && (lynxCardStruct3 = aweme.lynxCardStruct) != null && lynxCardStruct3.isLynxCard && (lynxCardStruct4 = aweme.lynxCardStruct) != null && lynxCardStruct4.cardType == 1) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refactorEnable lynxInfoMatch false,aid=");
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",isLynxCard=");
        if (aweme != null && (lynxCardStruct2 = aweme.lynxCardStruct) != null) {
            boolValueOf = Boolean.valueOf(lynxCardStruct2.isLynxCard);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(",cardType=");
        if (aweme != null && (lynxCardStruct = aweme.lynxCardStruct) != null) {
            numValueOf = Integer.valueOf(lynxCardStruct.cardType);
        }
        sb.append(numValueOf);
        C1677660teL.LIZ("refactor", StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.InterfaceC1673860tYD
    public final boolean LJIIIIZZ(Aweme aweme, String str) {
        return LIZLLL(aweme, str);
    }

    @Override // X.InterfaceC1673860tYD
    public final boolean LIZLLL(Aweme aweme, String str) {
        if (aweme == null) {
            return false;
        }
        if (C1093580eSH.LIZIZ.getCommonService().LIZIZ(aweme)) {
            return true;
        }
        boolean zLJIIJJI = LJIIJJI(aweme);
        if (zLJIIJJI && str != null) {
            try {
                HashSet<String> hashSet = LIZIZ;
                if (!hashSet.contains(str)) {
                    hashSet.add(str);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("event_type", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("forward_upgrade_scene", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.forward.service.RefactorServiceImpl", "com.ss.android.ugc.aweme.forward.service.RefactorServiceImpl", "enableV2", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)Z", "0");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.for1.se.ref6", "enav2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return zLJIIJJI;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return zLJIIJJI;
    }

    @Override // X.InterfaceC1673860tYD
    public final View LJIIIZ(Context ctx, Aweme aweme) {
        int iLJIIJ;
        String str;
        LynxCardStruct lynxCardStruct;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int iLJIIJ2 = ViewCompat.MEASURED_STATE_MASK;
        try {
            if (aweme == null || (lynxCardStruct = aweme.lynxCardStruct) == null || (str = lynxCardStruct.lynxParams) == null) {
                str = "";
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("bg_color");
            if (jSONObjectOptJSONObject != null) {
                String string = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "start");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                iLJIIJ = LJIIJ(string);
                try {
                    String string2 = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "end");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    iLJIIJ2 = LJIIJ(string2);
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.for1.se.ref6", "cnatbg", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return C1328240kYl.LIZ(iLJIIJ, iLJIIJ2, ctx);
                }
            } else {
                jSONObjectOptJSONObject = null;
                iLJIIJ = ViewCompat.MEASURED_STATE_MASK;
            }
            Result.m1866constructorimpl(jSONObjectOptJSONObject);
        } catch (Throwable th2) {
            th = th2;
            iLJIIJ = ViewCompat.MEASURED_STATE_MASK;
        }
        return C1328240kYl.LIZ(iLJIIJ, iLJIIJ2, ctx);
    }

    @Override // X.InterfaceC1673860tYD
    public final ShareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1 LJII(Context ctx, int i, Aweme aweme, int i2) {
        List<String> urlList;
        UrlModel originCover;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Flow[] flowArr = new Flow[1];
        Video video = aweme.getVideo();
        if (video != null && (originCover = video.getOriginCover()) != null) {
            urlList = originCover.getUrlList();
        } else {
            urlList = null;
        }
        flowArr[0] = ShareStoryFlowsKt.downloadImageFlow(ctx, urlList);
        return new ShareStoryPlayerWidgets$createPublishCoverNonPostscript$$inlined$combine$1(flowArr, ctx, objectRef, aweme, i, i2);
    }
}
