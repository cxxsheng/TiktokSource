package com.bytedance.android.live.revlink.impl.pk.dialog.fragment;

import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486680ogJ;
import X.C15979067i;
import X.C17G4;
import X.C20936016pX;
import X.C210229178m;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC20867216eR;
import X.InterfaceC210136174x;
import X.InterfaceC210254179l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class InteractPkReserveView extends ConstraintLayout implements InterfaceC210254179l {
    public C849740XEz a;
    public C849740XEz b;
    public C210229178m c;
    public View d;
    public LinkedList<Object> e;
    public Function1<? super Boolean, Unit> f;
    public InterfaceC210136174x g;
    public final long h;
    public boolean i;

    public final void setUserVisibleHint(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.di.fra.InteractPkReserveView", "com_bytedance_android_live_revlink_impl_pk_dialog_fragment_InteractPkReserveView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        if (r0.isEmpty() != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(com.bytedance.android.livesdk.link.model.IReserveRecordResponse r13) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkReserveView.D1(com.bytedance.android.livesdk.link.model.IReserveRecordResponse):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPkReserveView(Context context, AttributeSet attributeSet) throws Throwable {
        long roomId;
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bc6, this, true);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        this.h = roomId;
    }

    public static void E1(int i, boolean z) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i == 0) {
            str = "invite";
        } else {
            str = "invited";
        }
        linkedHashMap.put("tab", str);
        if (z) {
            linkedHashMap.put("source", "pk_invited_popup");
        } else {
            linkedHashMap.put("source", "pk_record");
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_invite_record_page_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    @Override // X.InterfaceC210254179l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.LinkedList<java.lang.Object> r0 = r7.e
            r5 = 0
            if (r0 != 0) goto L10
            java.lang.String r0 = "recordList"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r5
        L10:
            r0.clear()
            X.0XEz r0 = r7.a
            java.lang.String r1 = "mAdapter"
            if (r0 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r5
        L1d:
            java.util.List<?> r0 = r0.a
            r0.clear()
            X.0XEz r0 = r7.a
            if (r0 != 0) goto L2a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r5
        L2a:
            r0.notifyDataSetChanged()
            X.178m r1 = r7.c
            java.lang.String r6 = "presenter"
            if (r1 != 0) goto L37
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r1 = r5
        L37:
            io.reactivex.disposables.Disposable r0 = r1.LIZIZ
            if (r0 == 0) goto L3e
            r0.dispose()
        L3e:
            r1.LIZJ = r8
            java.lang.String r0 = ""
            r1.LIZLLL = r0
            android.view.View r0 = r7.d
            if (r0 != 0) goto L4e
            java.lang.String r0 = "mPreloadProgressIcon"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r5
        L4e:
            r4 = 0
            r0.setVisibility(r4)
            r3 = 2131398262(0x7f0a8e76, float:1.8417316E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r3)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto L84
            int r2 = r0.getChildCount()
            if (r2 < 0) goto L86
        L63:
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r3)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto L7f
            android.view.View r1 = r0.getChildAt(r4)
            if (r1 == 0) goto L7f
            r1.setBackground(r5)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r0 = "#80161823"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r1.setTextColor(r0)
        L7f:
            if (r4 == r2) goto L86
            int r4 = r4 + 1
            goto L63
        L84:
            r2 = 0
            goto L63
        L86:
            X.178m r0 = r7.c
            if (r0 != 0) goto L91
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
        L8d:
            r5.LIZ()
            return
        L91:
            r5 = r0
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkReserveView.LJIILL(int, java.lang.String):void");
    }
}
