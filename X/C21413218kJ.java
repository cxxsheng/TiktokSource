package X;

import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.command.BaseLayerCommand;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import com.ss.android.videoshop.layer.toolbar.ToolbarLayer;
import com.ss.android.videoshop.layer.widget.SSSeekBar;
import com.ss.android.videoshop.utils.TimeUtils;

/* renamed from: X.18kJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21413218kJ implements InterfaceC836700WlF {
    public final /* synthetic */ ViewOnClickListenerC21413118kI LIZ;

    public C21413218kJ(ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI) {
        this.LIZ = viewOnClickListenerC21413118kI;
    }

    public final void LIZIZ(SSSeekBar sSSeekBar) {
        InterfaceC836710WlG interfaceC836710WlG;
        ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI = this.LIZ;
        viewOnClickListenerC21413118kI.s = false;
        if (sSSeekBar != null && (interfaceC836710WlG = viewOnClickListenerC21413118kI.w) != null) {
            ((ToolbarLayer) interfaceC836710WlG).LIZJ();
            ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI2 = this.LIZ;
            ToolbarLayer toolbarLayer = (ToolbarLayer) viewOnClickListenerC21413118kI2.w;
            toolbarLayer.execCommand(new BaseLayerCommand(209, Long.valueOf(toolbarLayer.LJ(viewOnClickListenerC21413118kI2.r))));
        }
    }

    public final void LIZ(float f, boolean z) {
        int duration;
        ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI = this.LIZ;
        if (!viewOnClickListenerC21413118kI.s || z) {
            viewOnClickListenerC21413118kI.r = f;
            InterfaceC836710WlG interfaceC836710WlG = viewOnClickListenerC21413118kI.w;
            if (interfaceC836710WlG == null) {
                return;
            }
            long jLJ = ((ToolbarLayer) interfaceC836710WlG).LJ(f);
            VideoStateInquirer videoStateInquirer = ((BaseVideoLayer) this.LIZ.w).getVideoStateInquirer();
            if (videoStateInquirer != null) {
                duration = videoStateInquirer.getDuration();
            } else {
                duration = 0;
            }
            TextView textView = this.LIZ.d;
            if (textView != null) {
                textView.setText(TimeUtils.milliSecondsToTimer(jLJ));
            }
            TextView textView2 = this.LIZ.f;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TimeUtils.milliSecondsToTimer(jLJ));
                sb.append("/");
                sb.append(TimeUtils.milliSecondsToTimer(duration));
                textView2.setText(StringBuilderCache.release(sb));
            }
        }
    }
}
