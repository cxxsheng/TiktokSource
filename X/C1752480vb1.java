package X;

import android.graphics.drawable.Animatable;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomScrollTaskServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImChatFpsReportUseDropFrameExperiment;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import kotlin.jvm.internal.ALambdaS311S0300000_37;

/* renamed from: X.0vb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752480vb1 extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ C575300Mab LIZ;
    public final /* synthetic */ Message LIZIZ;
    public final /* synthetic */ boolean LIZJ;

    public C1752480vb1(C575300Mab c575300Mab, Message message, boolean z) {
        this.LIZ = c575300Mab;
        this.LIZIZ = message;
        this.LIZJ = z;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        final AnimatedDrawable2 animatedDrawable2;
        final ImageInfo imageInfo = (ImageInfo) obj;
        super.onFinalImageSet(str, imageInfo, animatable);
        C575300Mab c575300Mab = this.LIZ;
        View view = c575300Mab.itemView;
        Message message = this.LIZIZ;
        view.setTag(c575300Mab.s4(message, this.LIZJ, C0MGX.LJI(message, null, false, 6)));
        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
            if (ImChatFpsReportUseDropFrameExperiment.LIZ()) {
                final C575300Mab c575300Mab2 = this.LIZ;
                animatedDrawable2.setDrawListener(new InterfaceC1891030zCU() { // from class: X.0vb7
                    @Override // X.InterfaceC1891030zCU
                    public final void LIZ(boolean z, long j, long j2, long j3) {
                        List<Long> list = ImDropMonitor.LIZ;
                        long j4 = 1000;
                        ImDropMonitor.LIZIZ(ActionType.ANIMATION_DRAW, j * j4 * j4, j4 * j2 * j4, new ALambdaS311S0300000_37(c575300Mab2, animatedDrawable2, imageInfo, 32));
                    }
                });
            }
            if (ImAbChatRoomScrollOptimizeV1.LIZIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dismissTask onSet1 ");
                sb.append(this.LIZ.m5);
                sb.append(' ');
                sb.append(this);
                IMLog.i("storyPictureVh", StringBuilderCache.release(sb));
                C575300Mab c575300Mab3 = this.LIZ;
                ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic = c575300Mab3.Y4;
                if (chatRoomScrollTaskServiceLogic != null) {
                    chatRoomScrollTaskServiceLogic.LJIIZILJ(c575300Mab3.m5);
                }
                this.LIZ.m5 = C1752610vbE.LIZ(animatedDrawable2);
                C575300Mab c575300Mab4 = this.LIZ;
                ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic2 = c575300Mab4.Y4;
                if (chatRoomScrollTaskServiceLogic2 != null) {
                    chatRoomScrollTaskServiceLogic2.LJIILLIIL(c575300Mab4.m5);
                }
            }
        }
    }
}
