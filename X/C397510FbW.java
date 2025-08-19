package X;

import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendLandScapeFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateFragment;
import com.ss.android.ugc.aweme.im.sdk.group.xr.CallingInviteFiendPureFragment;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0FbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397510FbW {
    public static final C397510FbW LIZ = new C397510FbW();

    public static Fragment LIZ(int i, EnterRelationParams enterRelationParams) {
        String string;
        String str;
        String str2;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("from", "fragment");
        pairArr[1] = TuplesKt.to("list_type", String.valueOf(i));
        String str3 = "";
        if (enterRelationParams == null || (string = Integer.valueOf(enterRelationParams.d).toString()) == null) {
            string = "";
        }
        pairArr[2] = TuplesKt.to("member_list_type", string);
        if (enterRelationParams == null || (str = enterRelationParams.F) == null) {
            str = "";
        }
        pairArr[3] = TuplesKt.to("enter_from", str);
        if (enterRelationParams != null && (str2 = enterRelationParams.E) != null) {
            str3 = str2;
        }
        pairArr[4] = TuplesKt.to("enter_method", str3);
        C1866710yZG.LJFF("relation_select_factory", MapsKt__MapsKt.mapOf(pairArr));
        switch (i) {
            case 0:
                if (enterRelationParams != null && enterRelationParams.f10894Y == 0) {
                    break;
                } else {
                    break;
                }
                break;
            case 2:
            case 3:
            case 49:
                if (enterRelationParams != null && enterRelationParams.f10894Y == 0) {
                    break;
                } else {
                    break;
                }
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                C396920FaZ c396920FaZLJJJJZ = PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJJZ();
                if (c396920FaZLJJJJZ == null) {
                    break;
                }
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                CallingInviteFiendBottomSheetFragmentV2 callingInviteFiendBottomSheetFragmentV2LJJIJ = PlatformAbility.LIZIZ.getXrtcAwemeService().LJJIJ();
                if (callingInviteFiendBottomSheetFragmentV2LJJIJ == null) {
                    break;
                }
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                CallingInviteFiendLandScapeFragmentV2 callingInviteFiendLandScapeFragmentV2LJJJZ = PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJZ();
                if (callingInviteFiendLandScapeFragmentV2LJJJZ == null) {
                    break;
                }
                break;
            case 40:
                CallingInviteFiendPureFragment callingInviteFiendPureFragmentLJJJLL = PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJLL();
                if (callingInviteFiendPureFragmentLJJJLL == null) {
                    break;
                }
                break;
        }
        return new GroupCreateFragment();
    }
}
