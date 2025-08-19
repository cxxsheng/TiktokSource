package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.model.OpenChooseMusicParam;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SGQ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SGQ {
    public static void LIZ(FragmentActivity context, String str, String str2, String str3, boolean z, boolean z2, String str4, int i, String str5, boolean z3, OpenChooseMusicParam openChooseMusicParam, boolean z4, int i2, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = new Bundle();
        AVChallenge aVChallenge = C701580RXd.LIZ;
        if (aVChallenge != null) {
            bundle.putString("challenge", aVChallenge.cid);
        } else if (str3 != null) {
            bundle.putString("challenge", str3);
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("first_sticker_music_ids", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("first_sticker_id", str2);
        }
        bundle.putBoolean("has_lyric", true);
        bundle.putSerializable("ext_open_choose_music_param", openChooseMusicParam);
        bundle.putSerializable("is_recommend_clip", Boolean.valueOf(openChooseMusicParam.isRecommendClip()));
        if (z4) {
            bundle.putBoolean("hide_cancel_music_ui", true);
        }
        bundle.putInt("video_length", i2);
        bundle.putBoolean("hide_cut", false);
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        AVChooseMusicRequest aVChooseMusicRequest = new AVChooseMusicRequest();
        String string = context.getString(R.string.__res_0x7f11113d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        aVChooseMusicRequest.LJLJJLL(string);
        aVChooseMusicRequest.LJJJJLI(context.getString(R.string.__res_0x7f11079a));
        aVChooseMusicRequest.LJLIIIL(null);
        aVChooseMusicRequest.LJJLIIIJLLLLLLLZ(0);
        aVChooseMusicRequest.LJJLJLI(z);
        aVChooseMusicRequest.LJJJJJL(z2);
        aVChooseMusicRequest.LJJJJJ(bundle);
        aVChooseMusicRequest.LJLILLLLZI(str4);
        aVChooseMusicRequest.LJLIL(i);
        aVChooseMusicRequest.LJJJLIIL(str5);
        aVChooseMusicRequest.LJLJL(0);
        aVChooseMusicRequest.LJJJLL(i2);
        aVChooseMusicRequest.LJJZZIII(null);
        aVChooseMusicRequest.LJL(null);
        aVChooseMusicRequest.LJJZZI(null);
        aVChooseMusicRequest.LJLJI(z3);
        aVChooseMusicRequest.LJLIIL(openChooseMusicParam.getMusicStartTime());
        aVChooseMusicRequest.LJJLIIIJL(openChooseMusicParam.isMusicLoop());
        aVChooseMusicRequest.LJLJJL(openChooseMusicParam.isManualControlLoopEnable());
        aVChooseMusicRequest.LJJJJI(false);
        aVChooseMusicRequest.LJJL(openChooseMusicParam.getMusicEditedFrom());
        c1aohLJLJLLL.LJJIL(context, aVChooseMusicRequest, function1, function0);
    }
}
