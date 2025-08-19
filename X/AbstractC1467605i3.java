package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05i3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC1467605i3 extends LinearLayout implements InterfaceC1467505i2 {
    public final List<C1467705i4<?>> a;
    public boolean b;
    public InterfaceC1467405i1 c;

    @Override // X.InterfaceC1467505i2
    public void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract void LIZJ();

    public final void setCountDownProvider(InterfaceC1467405i1 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.c = provider;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.top3.v.tag12.bas227", "com_bytedance_locallife_aweme_groupon_bizmodule_toptools_view_tagview_BaseLifeMallTagListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(List<TagDesc> list) {
        Object objCreateFailure;
        Object next;
        Function1<Context, T> function1;
        if (!this.b) {
            LIZJ();
            this.b = true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (list == null) {
            return;
        }
        for (TagDesc tagDesc : list) {
            Object obj = null;
            try {
                Iterator it = ((ArrayList) this.a).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C1467705i4) next).LIZ.invoke(tagDesc).booleanValue()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1467705i4 c1467705i4 = (C1467705i4) next;
                if (c1467705i4 == null || (function1 = c1467705i4.LIZIZ) == 0) {
                    objCreateFailure = null;
                } else {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    objCreateFailure = (InterfaceC1467805i5) function1.invoke(context);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.v.tag12.bas227", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            InterfaceC1467805i5 interfaceC1467805i5 = (InterfaceC1467805i5) obj;
            if (interfaceC1467805i5 != null) {
                interfaceC1467805i5.setCountDownProvider(this.c);
                interfaceC1467805i5.setTagViewCallback(this);
                interfaceC1467805i5.LJIJI(tagDesc);
                interfaceC1467805i5.LJIIJ(this, tagDesc);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC1467605i3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final <T extends InterfaceC1467805i5> void LIZLLL(Function1<? super TagDesc, Boolean> matcher, Function1<? super Context, ? extends T> creator) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        Intrinsics.checkNotNullParameter(creator, "creator");
        ((ArrayList) this.a).add(new C1467705i4(matcher, creator));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1467605i3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
    }
}
