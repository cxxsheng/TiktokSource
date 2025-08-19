package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleStatus;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q98, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q98 extends LinkmicSubtitleBusinessWidget {
    public C0Q9Z z;

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final boolean Bh() {
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final boolean Jg() {
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final boolean Wh() {
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final void Dh() {
        C0Q9Z c0q9z = this.z;
        if (c0q9z != null) {
            c0q9z.LJFF();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final void Eh() {
        C0Q9Z c0q9z = this.z;
        if (c0q9z != null) {
            c0q9z.LIZLLL();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final void Fh() {
        C0Q9Z c0q9z = this.z;
        if (c0q9z != null) {
            c0q9z.LIZJ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final void Hh() {
        C0Q9Z c0q9z = this.z;
        if (c0q9z != null) {
            c0q9z.LJ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final void Ih() {
        C0Q9Z c0q9z = this.z;
        if (c0q9z != null) {
            c0q9z.LIZIZ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final void Jh() {
        C0Q9Z c0q9z = this.z;
        if (c0q9z != null) {
            c0q9z.LIZ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final void Ig() {
        C317220COv c317220COvLJI;
        InterfaceC313400CAd interfaceC313400CAd;
        C0Q9Z c0q9z = this.z;
        if (c0q9z != null && (c317220COvLJI = c0q9z.LJI()) != null && (interfaceC313400CAd = c317220COvLJI.LIZLLL) != null) {
            interfaceC313400CAd.LJIJJ(this, true);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final boolean Kg() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final void Lh() {
        C317220COv c317220COvLJI;
        InterfaceC313400CAd interfaceC313400CAd;
        C0Q9Z c0q9z = this.z;
        if (c0q9z != null && (c317220COvLJI = c0q9z.LJI()) != null && (interfaceC313400CAd = c317220COvLJI.LIZLLL) != null) {
            interfaceC313400CAd.LJIJ(this);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        ALogger.i("RadioStageContainerWidget", "[RadioSubtitleBusinessWidget][AudioSubtitle] onCreate");
        this.h.put("radiolink_stage_is_insert", Boolean.TRUE);
        super.onCreate();
        th().al1().setValue(LinkmicSubtitleStatus.CHECK_IN);
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final ArrayList<ILinkPlayerInfoBridge> uh() {
        IBaseUser user;
        IRoom value;
        LinkPlayerInfo linkPlayerInfo = new LinkPlayerInfo();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
        if (room == null || (value = room.getValue()) == null || (user = value.getOwner()) == null) {
            user = C309360Bxj.LJIIJJI(this).getUser();
        }
        linkPlayerInfo.setUser(user);
        linkPlayerInfo.setInteractId(C0C58.LJIIL().LJFF);
        linkPlayerInfo.isEnlarged = true;
        ArrayList<ILinkPlayerInfoBridge> arrayList = new ArrayList<>();
        arrayList.add(linkPlayerInfo);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean zh() {
        /*
            r2 = this;
            boolean r0 = X.C307660Buz.LIZLLL()
            if (r0 == 0) goto L2e
            X.0Q9Z r0 = r2.z
            if (r0 == 0) goto L2c
            X.0COv r0 = r0.LJI()
            if (r0 == 0) goto L2c
            X.0CAd r0 = r0.LIZLLL
            if (r0 == 0) goto L2a
            com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager r0 = r0.LIZ()
            if (r0 == 0) goto L2a
            X.0CLQ r0 = r0.LLIIIILZ()
            if (r0 == 0) goto L2a
            boolean r1 = r0.LJ
            r0 = 1
            if (r1 != r0) goto L2a
        L25:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2a:
            r0 = 0
            goto L25
        L2c:
            r0 = 0
            return r0
        L2e:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Q98.zh():java.lang.Boolean");
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget
    public final void Mh(JsonObject extraObject) {
        Intrinsics.checkNotNullParameter(extraObject, "extraObject");
        C0Q9K.c.getClass();
        C0C5R c0c5rLIZ = C0Q9O.LIZ();
        if (c0c5rLIZ != null) {
            c0c5rLIZ.ze(extraObject);
        }
    }
}
