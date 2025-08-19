package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentLabel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033850ctw extends AbstractC1037950d0Y {
    public ViewStubDelegate<LinearLayout> LJII;

    public final Map<String, String> LJJ(String str) {
        String text;
        CommentItemViewState commentItemViewState;
        Comment comment;
        CommentLabel headerLabelInfo;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        InterfaceC1051350dMA commentTrackNode;
        C03B7 c03b7 = new C03B7();
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ != null && (videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ.LJJIIZI()) != null && (commentTrackNode = videoCommentPageParamLJJIIZI.getCommentTrackNode()) != null) {
            C1051340dM9.LIZ(commentTrackNode, c03b7, str);
        }
        Map<String, Object> mapLIZJ = C1067440dm7.LIZJ(c03b7, CollectionsKt__CollectionsKt.emptyList());
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z == null || (commentItemViewState = c1037960d0Z.LIZ) == null || (comment = commentItemViewState.getComment()) == null || (headerLabelInfo = comment.getHeaderLabelInfo()) == null || (text = headerLabelInfo.getText()) == null) {
            text = "";
        }
        mapLIZJ.put("source_label_text", text);
        Map<String, String> mapLIZ = C01IR.LIZ(mapLIZJ);
        if (mapLIZ == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapLIZ;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Comment comment;
        CommentLabel headerLabelInfo;
        String text;
        Object objCreateFailure;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        ViewStubDelegate<LinearLayout> viewStubDelegate = this.LJII;
        if (viewStubDelegate != null) {
            CommentItemViewState commentItemViewState = state.LIZ;
            Object obj = null;
            if (commentItemViewState != null && (comment = commentItemViewState.getComment()) != null && (headerLabelInfo = comment.getHeaderLabelInfo()) != null && (text = headerLabelInfo.getText()) != null && text.length() != 0) {
                viewStubDelegate.LJII(0);
                TextView textView = (TextView) viewStubDelegate.LIZLLL(R.id.content);
                textView.setText(text);
                String color = headerLabelInfo.getColor();
                if (color != null && color.length() > 0) {
                    try {
                        objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ada.vh.com7.CommentLabelRightComponent", "ren", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    Integer num = (Integer) obj;
                    if (num != null) {
                        textView.setTextColor(num.intValue());
                    }
                }
                Map<String, String> mapLJJ = LJJ("comment_source_label_show");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(mapLJJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_source_label_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.adapter.vh.components.CommentLabelRightComponent", "com.ss.android.ugc.aweme.comment.adapter.vh.components.CommentLabelRightComponent", "postEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                return;
            }
            viewStubDelegate.LJII(8);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        ViewStubDelegate<LinearLayout> viewStubDelegateLIZ = C1037840d0N.LIZ(R.id.n6t, itemView, false);
        this.LJII = viewStubDelegateLIZ;
        if (viewStubDelegateLIZ != null) {
            viewStubDelegateLIZ.LJFF(new ACListenerS61S0100000_24(this, 37));
        }
    }
}
