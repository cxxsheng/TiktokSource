package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;

/* renamed from: X.06Kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1631006Kb extends InterfaceC16002068f {
    Class<? extends AbsMergeWidget> LIZIZ();

    Object[] getArgs();

    boolean isHighPriorityAsyncLoad();

    boolean isServiceWidget();

    boolean loadAsync();

    boolean needBuildContainer();

    ViewGroup widgetContainer(Context context);

    InterfaceC1629306Jk<? extends LayerContext> widgetFactory();
}
