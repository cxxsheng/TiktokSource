package X;

import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistEditActivity;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistTextEditActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540850L2y {
    public static void LIZ(MusicPlaylistEditActivity activity, int i, CharSequence charSequence, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) MusicPlaylistTextEditActivity.class);
        Bundle bundle = new Bundle();
        bundle.putCharSequence("KEY_ORIGINAL_VALUE", charSequence);
        bundle.putInt("KEY_TYPE", i);
        bundle.putBoolean("mini_luna", z);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i2);
    }
}
