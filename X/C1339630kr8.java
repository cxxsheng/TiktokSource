package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.experiment.BlockStickerPublishViewSettingsV2;
import com.ss.android.ugc.aweme.main.experiment.PublishSpecialAlien;
import com.ss.ugc.aweme.EffectGuideStruct;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.PublishPlusAlienation;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339630kr8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        EffectGuideStruct effectGuideStruct;
        if (!((Boolean) PublishSpecialAlien.LIZ.getValue()).booleanValue() || aweme == null || (effectGuideStruct = aweme.effectGuideV2) == null || !effectGuideStruct.showGuide || effectGuideStruct.icon == null || TextUtils.isEmpty(effectGuideStruct.effectId)) {
            return false;
        }
        ArrayList arrayList = (ArrayList) BlockStickerPublishViewSettingsV2.LIZIZ.getValue();
        if (arrayList != null && (!arrayList.isEmpty()) && CollectionsKt___CollectionsKt.contains(arrayList, effectGuideStruct.effectId)) {
            return false;
        }
        PublishPlusAlienation publishPlusAlienation = aweme.publishPlusAlienation;
        if ((publishPlusAlienation != null && publishPlusAlienation.alienationType == 2) || C2252381Cz3.LIZIZ.LJ().LJIIL(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(AbstractC21647719h2 abstractC21647719h2) {
        Fragment fragmentYk1;
        FragmentActivity activity;
        if (Intrinsics.areEqual("HOME", abstractC21647719h2.j)) {
            Fragment fragmentYk12 = abstractC21647719h2.Yk1();
            if (fragmentYk12 == null) {
                return false;
            }
            if (fragmentYk12 instanceof InterfaceC2209291BSa) {
                FragmentActivity activity2 = fragmentYk12.getActivity();
                if (activity2 == null) {
                    return false;
                }
                IMFPageAbility.LLZ.getClass();
                Fragment fragmentLIZ = IMFPageAbility.Companion.LIZ(activity2);
                if (fragmentLIZ == null) {
                    return false;
                }
                if ((fragmentLIZ instanceof C1B2O) && Intrinsics.areEqual("homepage_hot", ((C1B2O) fragmentLIZ).getEventType())) {
                    return true;
                }
            }
        }
        if (Intrinsics.areEqual("FAMILIAR", abstractC21647719h2.j)) {
            return true;
        }
        if (!Intrinsics.areEqual("HOME", abstractC21647719h2.j) || (fragmentYk1 = abstractC21647719h2.Yk1()) == null || !(fragmentYk1 instanceof InterfaceC2209291BSa) || (activity = fragmentYk1.getActivity()) == null) {
            return false;
        }
        IMFPageAbility.LLZ.getClass();
        Fragment fragmentLIZ2 = IMFPageAbility.Companion.LIZ(activity);
        if (fragmentLIZ2 != null && (fragmentLIZ2 instanceof C1B2O)) {
            C1B2O c1b2o = (C1B2O) fragmentLIZ2;
            if (Intrinsics.areEqual("homepage_follow", c1b2o.getEventType()) || Intrinsics.areEqual("homepage_familiar", c1b2o.getEventType())) {
                return true;
            }
        }
        return false;
    }

    public static void LIZJ(boolean z, String str, String str2, MvInfo mvInfo) {
        String str3;
        String str4;
        String str5;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_show", str3);
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            eventMapBuilderNewBuilder.appendParam("prop_id", str2);
        }
        Integer numValueOf = null;
        if (mvInfo != null && (str4 = mvInfo.id) != null && !StringsKt__StringsKt.isBlank(str4) && mvInfo != null && Integer.valueOf(mvInfo.mvType) != null) {
            if (mvInfo != null) {
                str5 = mvInfo.id;
            } else {
                str5 = null;
            }
            eventMapBuilderNewBuilder.appendParam("mv_id", str5);
            if (mvInfo != null) {
                numValueOf = Integer.valueOf(mvInfo.mvType);
            }
            eventMapBuilderNewBuilder.appendParam("mv_type", numValueOf);
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            eventMapBuilderNewBuilder.appendParam("not_show_reason", str);
        }
        if (!StringsKt__StringsKt.isBlank("bottom")) {
            eventMapBuilderNewBuilder.appendParam("entrance_position", "bottom");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_publish_plus_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.mpf.publishsticker.PublishStickerHelper", "com.ss.android.ugc.aweme.tools.external.mpf.publishsticker.PublishStickerHelper", "mobPublishSticker", "(ZLjava/lang/String;Ljava/lang/String;Lcom/ss/ugc/aweme/MvInfo;Ljava/lang/String;)V", "0");
    }
}
