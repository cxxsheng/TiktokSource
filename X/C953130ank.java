package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.ability.RtsBridge;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0ank, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953130ank extends AbstractC925730a5Y {
    public C953150anm<Map<String, Object>> o;
    public String p = "";
    public String q = "";
    public String r = "";
    public C953140anl s = new OnMessageListener(this) { // from class: X.0anl
        public C953130ank a;

        {
            Intrinsics.checkNotNullParameter(this, "livePreviewGroupLiveWidget");
            this.a = this;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[PHI: r1
          0x0027: PHI (r1v6 java.lang.String) = (r1v0 java.lang.String), (r1v7 java.lang.String) binds: [B:13:0x0025, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x002d A[PHI: r1
          0x002d: PHI (r1v5 java.lang.String) = (r1v0 java.lang.String), (r1v6 java.lang.String) binds: [B:13:0x0025, B:15:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r2v3, types: [T extends java.util.Map<java.lang.String, ? extends java.lang.Object>, java.lang.Object, java.util.Map] */
        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r15) {
            /*
                Method dump skipped, instructions count: 257
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C953140anl.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
        }
    };

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.uig;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        int intType = MessageType.GROUP_COMPONENT_CONTAINER_MESSAGE.getIntType();
        C953140anl c953140anl = this.s;
        if (c953140anl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onMessageListener");
            c953140anl = null;
        }
        oi(intType, c953140anl);
        vi();
    }

    public final void vi() {
        C617400O3j c617400O3jLIZ;
        C617400O3j c617400O3jLIZ2;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            C953150anm<Map<String, Object>> c953150anm = this.o;
            if (c953150anm != null) {
                c617400O3jLIZ2 = c953150anm.LIZ();
            } else {
                c617400O3jLIZ2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c617400O3jLIZ2);
        }
        ViewGroup viewGroup2 = this.containerView;
        Intrinsics.checkNotNull(viewGroup2);
        viewGroup2.setVisibility(8);
        C953150anm<Map<String, Object>> c953150anm2 = this.o;
        if (c953150anm2 != null && (c617400O3jLIZ = c953150anm2.LIZ()) != null) {
            c617400O3jLIZ.a.destroy();
            c617400O3jLIZ.b.release();
        }
        C953150anm<Map<String, Object>> c953150anm3 = this.o;
        if (c953150anm3 != null) {
            C617400O3j c617400O3jLIZ3 = c953150anm3.LIZ();
            c617400O3jLIZ3.a.destroy();
            c617400O3jLIZ3.b.release();
            RtsBridge rtsBridge = c953150anm3.LIZJ;
            if (rtsBridge != null) {
                rtsBridge.release();
            }
            c953150anm3.LIZJ = null;
        }
        this.o = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        String string;
        String anchorId;
        String str = "";
        if (room == null || (string = Long.valueOf(room.getRoomId()).toString()) == null) {
            string = "";
        }
        this.q = string;
        if (room != null && (anchorId = room.getAnchorId()) != null) {
            str = anchorId;
        }
        this.r = str;
        int intType = MessageType.GROUP_COMPONENT_CONTAINER_MESSAGE.getIntType();
        C953140anl c953140anl = this.s;
        if (c953140anl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onMessageListener");
            c953140anl = null;
        }
        Lg(intType, c953140anl);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        boolean zMo323isGroupLive;
        String string;
        IRoomOthersData roomOthers;
        IGroupLiveData groupData;
        if (room != null && (roomOthers = room.getRoomOthers()) != null && (groupData = roomOthers.getGroupData()) != null) {
            zMo323isGroupLive = groupData.mo323isGroupLive();
        } else {
            zMo323isGroupLive = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[canLoad] isGroupLiveRoom: ");
        sb.append(zMo323isGroupLive);
        sb.append(", roomID: ");
        if (room != null) {
            string = Long.valueOf(room.getRoomId()).toString();
        } else {
            string = null;
        }
        sb.append(string);
        C1EWD.LIZJ(4, "LivePreviewGroupLiveWidget", StringBuilderCache.release(sb));
        if (C06KK.LIZ("live_preview_group_live_visibility") && this.containerView != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[canLoad] containerView visibility: ");
            sb2.append(this.containerView.getVisibility());
            C1EWD.LIZJ(4, "LivePreviewGroupLiveWidget", StringBuilderCache.release(sb2));
            this.containerView.setVisibility(8);
        }
        if (!zMo323isGroupLive || !C06KK.LIZ("live_preview_group_live_show")) {
            return false;
        }
        return true;
    }

    public final void ui(String lynxURL, String containerPayload) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        C617400O3j c617400O3jLIZ;
        Intrinsics.checkNotNullParameter(lynxURL, "lynxURL");
        Intrinsics.checkNotNullParameter(containerPayload, "containerPayload");
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_payload", containerPayload), TuplesKt.to("room_id", this.q), TuplesKt.to("anchor_id", this.r), TuplesKt.to("live_preview", 1));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mapMutableMapOf);
        Pair[] pairArr = new Pair[4];
        if (mapAsMutableMap != null) {
            obj = mapAsMutableMap.get("container_payload");
        } else {
            obj = null;
        }
        pairArr[0] = TuplesKt.to("container_payload", obj);
        if (mapAsMutableMap != null) {
            obj2 = mapAsMutableMap.get("room_id");
        } else {
            obj2 = null;
        }
        pairArr[1] = TuplesKt.to("room_id", obj2);
        if (mapAsMutableMap != null) {
            obj3 = mapAsMutableMap.get("anchor_id");
        } else {
            obj3 = null;
        }
        pairArr[2] = TuplesKt.to("anchor_id", obj3);
        if (mapAsMutableMap != null) {
            obj4 = mapAsMutableMap.get("live_preview");
        } else {
            obj4 = null;
        }
        pairArr[3] = TuplesKt.to("live_preview", obj4);
        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr);
        Intrinsics.checkNotNull(mapMutableMapOf2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        Map mapAsMutableMap2 = TypeIntrinsics.asMutableMap(mapMutableMapOf2);
        C950140aiv.LJ(mapAsMutableMap2);
        this.o = new C953150anm<>(mapAsMutableMap2, context, lynxURL);
        this.p = lynxURL;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            C953150anm<Map<String, Object>> c953150anm = this.o;
            if (c953150anm != null) {
                c617400O3jLIZ = c953150anm.LIZ();
            } else {
                c617400O3jLIZ = null;
            }
            viewGroup.addView(c617400O3jLIZ);
        }
        ViewGroup viewGroup2 = this.containerView;
        Intrinsics.checkNotNull(viewGroup2);
        viewGroup2.setVisibility(0);
    }
}
