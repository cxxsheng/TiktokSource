package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553330LgG {
    public static MediaChooseDialogFragment LIZ(MediaChooseParameters parameters, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        MediaChooseDialogFragment mediaChooseDialogFragment = new MediaChooseDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra_choose_parameters", parameters);
        bundle.putSerializable("picure_choose_origin", 1);
        mediaChooseDialogFragment.setArguments(bundle);
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WallpaperSettingDialogFragment bind chatRoomFragment : ");
        sb.append(fragmentManager);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        mediaChooseDialogFragment.chatRoomFragmentManager = fragmentManager;
        return mediaChooseDialogFragment;
    }
}
