package X;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ktk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536210Ktk {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final LinearLayout LIZ;
    public final RecyclerView LIZIZ;
    public final RelativeLayout LIZJ;
    public final View LIZLLL;
    public final ConstraintLayout LJ;
    public final ImageView LJFF;
    public final EditText LJI;
    public final DuxButton LJII;

    public C536210Ktk(LinearLayout previewContainer, RecyclerView previewHeaderTab, RelativeLayout loadingContainer, View loadingView, ConstraintLayout passwordContainer, ImageView fileIcon, DmtTextView pwdTip, EditText inputPwd, DuxButton pwdConfirm) {
        Intrinsics.checkNotNullParameter(previewContainer, "previewContainer");
        Intrinsics.checkNotNullParameter(previewHeaderTab, "previewHeaderTab");
        Intrinsics.checkNotNullParameter(loadingContainer, "loadingContainer");
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        Intrinsics.checkNotNullParameter(passwordContainer, "passwordContainer");
        Intrinsics.checkNotNullParameter(fileIcon, "fileIcon");
        Intrinsics.checkNotNullParameter(pwdTip, "pwdTip");
        Intrinsics.checkNotNullParameter(inputPwd, "inputPwd");
        Intrinsics.checkNotNullParameter(pwdConfirm, "pwdConfirm");
        this.LIZ = previewContainer;
        this.LIZIZ = previewHeaderTab;
        this.LIZJ = loadingContainer;
        this.LIZLLL = loadingView;
        this.LJ = passwordContainer;
        this.LJFF = fileIcon;
        this.LJI = inputPwd;
        this.LJII = pwdConfirm;
    }
}
