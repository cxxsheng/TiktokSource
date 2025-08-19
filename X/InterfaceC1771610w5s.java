package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.album.MomentAlbumLauncher;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0w5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public interface InterfaceC1771610w5s {
    void LIZ(int i, Function2 function2);

    Bundle LIZIZ(long j, Context context, boolean z, boolean z2);

    Bundle LIZJ(Context context, boolean z);

    void LIZLLL(Fragment fragment, Bundle bundle);

    MomentAlbumLauncher createMomentAlbumLauncher();

    String saveToSystemAlbumFile(String str, String str2, boolean z);
}
