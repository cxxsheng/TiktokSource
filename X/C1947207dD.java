package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1947207dD extends RecyclerView.Adapter<C1947307dE> {
    public final Context a;
    public final Room b;
    public final DataCenter c;
    public final Function1<String, Unit> d;
    public final Function0<Unit> e;
    public final int f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        AudienceVideoResolutionManager.LIZ.getClass();
        return AudienceVideoResolutionManager.LJI().size();
    }

    public final StreamUrl LLLLIL() {
        VSCameraInfo vSCameraInfoLJIILLIIL;
        IBaseStreamUrl iBaseStreamUrl;
        StreamUrl streamUrl;
        if (C04YG.LIZLLL(RoomContext.R9, this.c, 0L, 2) == null) {
            return this.b.getStreamUrl();
        }
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(this.c)) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI2 != null && (vSCameraInfoLJIILLIIL = interfaceC1876707GoLJIIJJI2.LJIILLIIL(this.c)) != null && (iBaseStreamUrl = vSCameraInfoLJIILLIIL.streamUrl) != null && (streamUrl = (StreamUrl) ModelUtilsKt.LIZ(StreamUrl.class, iBaseStreamUrl)) != null) {
                return streamUrl;
            }
            return this.b.getStreamUrl();
        }
        return this.b.getStreamUrl();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014e A[PHI: r12
      0x014e: PHI (r12v1 com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality) = 
      (r12v0 com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality)
      (r12v5 com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality)
     binds: [B:77:0x014a, B:40:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0153 A[PHI: r10 r12
      0x0153: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:80:0x014f, B:43:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x0153: PHI (r12v2 com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality) = 
      (r12v1 com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality)
      (r12v4 com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality)
     binds: [B:80:0x014f, B:43:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e4 A[EDGE_INSN: B:90:0x00e4->B:54:0x00e4 BREAK  A[LOOP:1: B:46:0x00c4->B:91:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLJI(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1947207dD.LLLLJI(java.lang.String):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), this.f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1947307dE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022c  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r11, int r12) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1947207dD.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public C1947207dD(Context context, Room room, DataCenter dataCenter, Function1 onSelectListener, Function0 dismissAction) {
        StreamUrl streamUrlLLLLIL;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(onSelectListener, "onSelectListener");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        this.a = context;
        this.b = room;
        this.c = dataCenter;
        this.d = onSelectListener;
        this.e = dismissAction;
        LiveCoreSDKData.Quality qualityLIZIZ = AudienceVideoResolutionManager.LIZIZ();
        if ((qualityLIZIZ == null || qualityLIZIZ.name == null) && (streamUrlLLLLIL = LLLLIL()) != null) {
            streamUrlLLLLIL.getDefaultQuality();
        }
        if (C07G4.LIZ.getValue().LIZ()) {
            i = R.layout.__res_0x7f0d3d3b;
        } else {
            i = R.layout.__res_0x7f0d3d3a;
        }
        this.f = i;
    }
}
