package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.Guideline;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.widget.PreviewAudioRoomLayoutWidget;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;

/* renamed from: X.0nZE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1443850nZE implements ViewTreeObserver.OnGlobalLayoutListener {
    public int[] a = new int[0];
    public final /* synthetic */ PreviewAudioRoomLayoutWidget b;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        PreviewAudioRoomLayoutWidget previewAudioRoomLayoutWidget = this.b;
        View view = previewAudioRoomLayoutWidget.p;
        if (view == null) {
            return;
        }
        Guideline guideline = (Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewAudioRoomLayoutWidget.contentView, R.id.ukj);
        int[] iArr = new int[2];
        View view2 = this.b.contentView;
        if (!(view2 instanceof ViewGroup)) {
            view2 = null;
        }
        UIUtils.getLocationInUpView(view2, view, iArr, false);
        if (!Arrays.equals(iArr, this.a)) {
            guideline.setGuidelineBegin(iArr[1] + view.getHeight());
            this.a = iArr;
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1443850nZE(PreviewAudioRoomLayoutWidget previewAudioRoomLayoutWidget) {
        this.b = previewAudioRoomLayoutWidget;
    }
}
