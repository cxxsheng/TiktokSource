package X;

import Y.ACListenerS41S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.06WC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06WC extends RowRecyclableWidget {
    public static final /* synthetic */ int g = 0;
    public ViewGroup a;
    public TextView b;
    public View c;
    public Room d;
    public C06WB e;
    public String f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3fc7;
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.d = null;
        this.e = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.contentView;
        TextView textView = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_u_res_0x7f0a9ebe);
        } else {
            viewGroup = null;
        }
        this.a = viewGroup;
        View view2 = this.contentView;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.x_s_res_0x7f0a9ebc);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.contentView;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.x_x_res_0x7f0a9ec1);
        }
        this.b = textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039 A[PHI: r12
      0x0039: PHI (r12v2 java.lang.String) = (r12v0 java.lang.String), (r12v3 java.lang.String) binds: [B:26:0x0047, B:22:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a A[PHI: r9
      0x004a: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:15:0x002a, B:13:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.Class<com.bytedance.android.live.room.IMicRoomService> r0 = com.bytedance.android.live.room.IMicRoomService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.room.IMiddlewareMicRoomService r1 = (com.bytedance.android.live.room.IMiddlewareMicRoomService) r1
            if (r1 == 0) goto L4d
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r14.d
            boolean r1 = r1.isMicRoom(r0)
            r0 = 1
            if (r1 != r0) goto L4d
            java.lang.String r2 = "carousel_room"
        L15:
            java.lang.String r8 = r14.f
            if (r8 != 0) goto L1f
            java.lang.String r0 = "userIdentity"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r8 = 0
        L1f:
            X.06WB r1 = r14.e
            java.lang.String r12 = ""
            if (r1 == 0) goto L29
            java.lang.String r9 = r1.LJII
            if (r9 != 0) goto L4a
        L29:
            r9 = r12
            if (r1 != 0) goto L4a
            r10 = 0
        L2e:
            if (r1 == 0) goto L47
            java.lang.String r0 = r1.LIZLLL
            if (r0 == 0) goto L47
            r12 = r0
        L35:
            java.lang.String r5 = r1.LJFF
            if (r5 != 0) goto L3b
        L39:
            java.lang.String r5 = "0"
        L3b:
            r3 = 0
            r6 = 0
            java.lang.String r7 = "0"
            r13 = 20
            r1 = r15
            X.C1688106cW.LIZIZ(r1, r2, r3, r5, r6, r7, r8, r9, r10, r12, r13)
            return
        L47:
            if (r1 == 0) goto L39
            goto L35
        L4a:
            long r10 = r1.LJ
            goto L2e
        L4d:
            java.lang.String r2 = "personal_room"
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06WC.Ig(java.lang.String):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Room room;
        String str;
        String strLJJIII;
        Boolean bool;
        DataCenter dataCenter = this.dataCenter;
        C06WB c06wb = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        } else {
            room = null;
        }
        this.d = room;
        if (room == null) {
            ViewGroup viewGroup = this.a;
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewGroup);
                return;
            }
            return;
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_anchor", (String) Boolean.FALSE)) != null && bool.booleanValue()) {
            str = "anchor";
        } else {
            str = "audience";
        }
        this.f = str;
        Room room2 = this.d;
        if (room2 != null) {
            c06wb = room2.officialChannelExtraInfo;
        }
        this.e = c06wb;
        TextView textView = this.b;
        if (textView != null) {
            if (c06wb == null || (strLJJIII = c06wb.LIZJ) == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a7bc);
            }
            textView.setText(strLJJIII);
        }
        View view = this.c;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 206));
        }
        Ig("show");
    }
}
