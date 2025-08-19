package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.lite.container.AnnieXLitePageContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.List;

/* renamed from: X.0px5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1535520px5 {
    void LIZ(ContextProviderFactory contextProviderFactory);

    void LIZIZ(ContextProviderFactory contextProviderFactory);

    void LIZJ();

    void LIZLLL(View view, IContainer iContainer, C1528280plP c1528280plP);

    void LJ(boolean z);

    void LJFF(DialogFragment dialogFragment, Bundle bundle);

    void LJI(Fragment fragment, Bundle bundle);

    AbstractC1539970q4G LJII(View view, AnnieXLitePageContainer annieXLitePageContainer);

    List<Object> LJIIIIZZ(Uri uri);

    void onActivityResult(int i, int i2, Intent intent);

    void onRelease();
}
