package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.07Ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1881207Ih extends AbsPagerAdapter {
    public final List<View> d;
    public final List<String> e;
    public View f;
    public final boolean g;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return (CharSequence) ((ArrayList) this.e).get(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1881207Ih(com.bytedance.android.livesdk.chatroom.roommanage.manage.LiveRoomManageListView2 r9) {
        /*
            r8 = this;
            android.content.Context r1 = r9.getContext()
            android.content.Context r0 = r9.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r8.<init>(r1, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r8.d = r3
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r8.e = r5
            r6 = 1
            r8.g = r6
            X.04YG r7 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0 = 0
            r4 = 3
            r2 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r7, r2, r0, r4)
            if (r0 == 0) goto L3c
            X.06eo r0 = r0.isAnchor()
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
        L3c:
            r8.g = r6
            X.06rv r0 = X.C1783506ru.d
            r0.getClass()
            boolean r7 = X.C1783606rv.LIZ()
            com.bytedance.android.livesdk.chatroom.LiveRoomPermission r0 = com.bytedance.android.livesdk.chatroom.LiveRoomPermission.LJIIJ
            boolean r0 = X.C1783606rv.LIZIZ(r0)
            java.lang.String r4 = "getContext(...)"
            if (r0 == 0) goto L65
            java.lang.String r0 = "屏蔽词"
            r5.add(r0)
            X.07LE r1 = new X.07LE
            android.content.Context r0 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r1.<init>(r0)
            r3.add(r1)
        L65:
            if (r6 != 0) goto L71
            if (r7 == 0) goto L71
            com.bytedance.android.livesdk.chatroom.LiveRoomPermission r0 = com.bytedance.android.livesdk.chatroom.LiveRoomPermission.LJIIIIZZ
            boolean r0 = X.C1783606rv.LIZIZ(r0)
            if (r0 == 0) goto L8b
        L71:
            java.lang.String r0 = "拉黑"
            r5.add(r0)
            com.bytedance.android.livesdk.chatroom.roommanage.manage.banuser.LiveRoomBanUserListView r2 = new com.bytedance.android.livesdk.chatroom.roommanage.manage.banuser.LiveRoomBanUserListView
            android.content.Context r1 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r9.a
            r2.<init>(r1, r0)
            r3.add(r2)
            if (r6 != 0) goto L93
            if (r7 == 0) goto L93
        L8b:
            com.bytedance.android.livesdk.chatroom.LiveRoomPermission r0 = com.bytedance.android.livesdk.chatroom.LiveRoomPermission.LJII
            boolean r0 = X.C1783606rv.LIZIZ(r0)
            if (r0 == 0) goto La9
        L93:
            java.lang.String r0 = "禁言"
            r5.add(r0)
            com.bytedance.android.livesdk.chatroom.roommanage.manage.bantalk.LiveRoomBanTalkListView r2 = new com.bytedance.android.livesdk.chatroom.roommanage.manage.bantalk.LiveRoomBanTalkListView
            android.content.Context r1 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r9.a
            r2.<init>(r1, r0)
            r3.add(r2)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1881207Ih.<init>(com.bytedance.android.livesdk.chatroom.roommanage.manage.LiveRoomManageListView2):void");
    }

    @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        return (View) ((ArrayList) this.d).get(i);
    }
}
