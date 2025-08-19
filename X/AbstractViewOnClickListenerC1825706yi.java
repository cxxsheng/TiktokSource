package X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.ext.ChangeIconThemeHelper;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractViewOnClickListenerC1825706yi implements InterfaceC1824506yW<InterfaceC1825806yj>, View.OnClickListener {
    public final InterfaceC1822806yF a;
    public final CompositeDisposable b;
    public InterfaceC1825806yj c;
    public final float d;

    public final boolean LIZIZ() {
        return DataCenterExtensionsKt.isAnchor(this.a.getDataCenter(), false);
    }

    @Override // X.InterfaceC1824506yW
    public final void onDetached() {
        C1806206vZ button;
        InterfaceC1824506yW<Object> interfaceC1824506yW;
        InterfaceC1825806yj interfaceC1825806yj = this.c;
        if (interfaceC1825806yj != null && (button = interfaceC1825806yj.getButton()) != null && (interfaceC1824506yW = button.l) != null) {
            interfaceC1824506yW.onDetached();
        }
        this.b.clear();
    }

    public AbstractViewOnClickListenerC1825706yi(InterfaceC1822806yF session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        this.b = new CompositeDisposable();
        this.d = 0.64f;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r11) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnClickListenerC1825706yi.onClick(android.view.View):void");
    }

    public static void LIZ(View view, InterfaceC1825806yj interfaceC1825806yj) {
        int i;
        Drawable background;
        Drawable drawableMutate;
        C1673606aB c1673606aB;
        if (((List) ChangeIconThemeHelper.LIZ.getValue()).contains(Long.valueOf(interfaceC1825806yj.getButton().h))) {
            if (C18561078q.LIZIZ() && interfaceC1825806yj.getButton().h == ToolbarButton.VS_INTERACTIVE.getId() && view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f086c36);
                return;
            }
            return;
        }
        if (interfaceC1825806yj.getButton().j == 1) {
            ExtendedToolbarButton extendedToolbarButton = interfaceC1825806yj.getButton().a;
            ToolbarButton toolbarButton = null;
            if (extendedToolbarButton.a) {
                if ((extendedToolbarButton instanceof C1673606aB) && (c1673606aB = (C1673606aB) extendedToolbarButton) != null) {
                    toolbarButton = c1673606aB.i;
                }
                if (toolbarButton != ToolbarButton.KTV_GROUP) {
                    return;
                }
            } else {
                return;
            }
        }
        if (C18561078q.LIZIZ()) {
            i = -15329245;
        } else {
            i = -1;
        }
        if (view != null && (background = view.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
            drawableMutate.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b0  */
    @Override // X.InterfaceC1824506yW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindData(java.lang.ref.WeakReference r24, X.InterfaceC1825806yj r25, android.view.View r26, int r27) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnClickListenerC1825706yi.bindData(java.lang.ref.WeakReference, java.lang.Object, android.view.View, int):void");
    }
}
