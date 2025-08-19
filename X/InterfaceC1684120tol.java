package X;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0tol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1684120tol extends InterfaceC1684020tob<ViewGroup> {
    void LIZJ();

    void LIZLLL(Function1<? super Bitmap, Unit> function1);

    void LJIIIIZZ(InterfaceC20093313cu interfaceC20093313cu);

    void LJIIIZ();

    void LJJIJIIJI(InterfaceC20176913qO interfaceC20176913qO);

    void LJJJJIZL();

    void LLIIJI(InterfaceC20176913qO interfaceC20176913qO);

    View getRenderView();

    Surface getSurface();

    VideoSurfaceHolder getSurfaceHolder();

    boolean isTextureAvailable();
}
