package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityFragment;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2386709Gs {
    public static void LIZ(FragmentActivity activity, AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        try {
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AlbumAuthorityFragment");
            if (fragmentFindFragmentByTag != null) {
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.als.sea.aut47.AlbumAuthorityFragment$Companion", "s", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        AlbumAuthorityFragment albumAuthorityFragment = new AlbumAuthorityFragment();
        if (avAlbumModel != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("album_model", avAlbumModel);
            albumAuthorityFragment.setArguments(bundle);
        }
        fragmentTransactionBeginTransaction.add(albumAuthorityFragment, "AlbumAuthorityFragment");
        try {
            Result.m1866constructorimpl(Integer.valueOf(fragmentTransactionBeginTransaction.commit()));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.al.als.sea.aut47.AlbumAuthorityFragment$Companion", "s", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
