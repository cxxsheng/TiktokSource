package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImAddCardShowAndClickMobSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellComposeAdapter;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellUI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.exview.ImAvatarImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1702830uIw extends C1710570uVQ implements InterfaceC1702770uIq, InterfaceC1702330uI8 {
    @Override // X.InterfaceC1702770uIq
    public final Map<String, String> mobExt() {
        BasicViewHolder basicViewHolder;
        InterfaceC1710670uVa<? extends C05I4> next;
        if (this.d) {
            Iterator<InterfaceC1710670uVa<? extends C05I4>> it = this.l.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1702770uIq) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC1710670uVa<? extends C05I4> interfaceC1710670uVa = next;
            if (interfaceC1710670uVa == null || !(interfaceC1710670uVa instanceof InterfaceC1702770uIq)) {
                return null;
            }
            return ((InterfaceC1702770uIq) interfaceC1710670uVa).mobExt();
        }
        AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = this.c;
        if (!(abstractViewOnClickListenerC1702500uIP instanceof BasicViewHolder) || (basicViewHolder = (BasicViewHolder) abstractViewOnClickListenerC1702500uIP) == null) {
            return null;
        }
        return basicViewHolder.mobExt();
    }

    @Override // X.C1710570uVQ, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        Message message;
        super.onAttachedToWindow();
        if (this.c == null && (message = this.u) != null) {
            C562270Lug.LIZ(message);
            CellInteract cellInteract = this.f3699t;
            if (cellInteract != null && cellInteract.LJJJJZ()) {
                C1705250uMq.LIZJ(message);
            }
            if (ImAddCardShowAndClickMobSettings.LIZ()) {
                C1710760uVj.LIZ((Context) this.g.getValue()).LIZIZ(message);
            }
        }
    }

    @Override // X.InterfaceC1702330uI8
    public final ImAvatarImageView R0(String targetUid) {
        BasicViewHolder basicViewHolder;
        String string;
        Object next;
        AvatarCellUI avatarCellUI;
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        if (this.d) {
            Message message = this.u;
            if (message != null) {
                string = Long.valueOf(message.getSender()).toString();
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, targetUid)) {
                return null;
            }
            Iterator it = ((ArrayList) this.l).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof AvatarCellUI) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof AvatarCellUI) || (avatarCellUI = (AvatarCellUI) next) == null) {
                return null;
            }
            return avatarCellUI.getAvatar();
        }
        AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = this.c;
        if (!(abstractViewOnClickListenerC1702500uIP instanceof BasicViewHolder) || (basicViewHolder = (BasicViewHolder) abstractViewOnClickListenerC1702500uIP) == null) {
            return null;
        }
        return basicViewHolder.R0(targetUid);
    }

    @Override // X.C1710570uVQ
    public final void i2(InterfaceC1706810uPM adapterData, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(adapterData, "adapterData");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.i2(adapterData, i, payloads);
    }

    @Override // X.InterfaceC1702770uIq
    public final void mobBindTime(long j, long j2, int i, int i2, Boolean bool, Message msg) {
        BasicViewHolder basicViewHolder;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.d) {
            for (InterfaceC1710670uVa<? extends C05I4> interfaceC1710670uVa : this.l) {
                if (interfaceC1710670uVa instanceof InterfaceC1702770uIq) {
                    ((InterfaceC1702770uIq) interfaceC1710670uVa).mobBindTime(j, j2, i, i2, bool, msg);
                }
            }
            return;
        }
        AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = this.c;
        if ((abstractViewOnClickListenerC1702500uIP instanceof BasicViewHolder) && (basicViewHolder = (BasicViewHolder) abstractViewOnClickListenerC1702500uIP) != null) {
            basicViewHolder.mobBindTime(j, j2, i, i2, bool, msg);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1702830uIw(View shellView, CellComposeAdapter adapter, C1710590uVS delegateCellHolder, AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP, boolean z, int i, int i2, InjectionAware injectionAware) {
        super(shellView, adapter, delegateCellHolder, abstractViewOnClickListenerC1702500uIP, z, i2, injectionAware);
        Intrinsics.checkNotNullParameter(shellView, "shellView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(delegateCellHolder, "delegateCellHolder");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
