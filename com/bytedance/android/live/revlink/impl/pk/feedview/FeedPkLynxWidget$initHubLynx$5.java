package com.bytedance.android.live.revlink.impl.pk.feedview;

import X.C171O;
import X.C17MI;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class FeedPkLynxWidget$initHubLynx$5 extends FunctionReferenceImpl implements Function0<Unit> {
    public FeedPkLynxWidget$initHubLynx$5(Object obj) {
        super(0, obj, FeedPkLynxWidget.class, "handleBack", "handleBack()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        View viewMd;
        ViewParent parent;
        boolean zAreEqual;
        ViewParent parent2;
        ViewParent parent3;
        FeedPkLynxWidget feedPkLynxWidget = (FeedPkLynxWidget) this.receiver;
        C17MI c17mi = feedPkLynxWidget.u;
        View viewMd2 = null;
        if (c17mi != null) {
            viewMd = c17mi.Md();
        } else {
            viewMd = null;
        }
        if (feedPkLynxWidget.LJIJ()) {
            if (viewMd != null && (parent3 = viewMd.getParent()) != null) {
                parent2 = parent3.getParent();
            } else {
                parent2 = null;
            }
            zAreEqual = Intrinsics.areEqual(parent2, feedPkLynxWidget.a);
        } else {
            if (viewMd != null) {
                parent = viewMd.getParent();
            } else {
                parent = null;
            }
            zAreEqual = Intrinsics.areEqual(parent, feedPkLynxWidget.a);
        }
        if (!zAreEqual && feedPkLynxWidget.a.getWidth() != 0 && feedPkLynxWidget.a.getHeight() != 0) {
            C17MI c17mi2 = feedPkLynxWidget.u;
            if (c17mi2 != null) {
                viewMd2 = c17mi2.Md();
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            C171O.LIZ(feedPkLynxWidget.v, layoutParams, feedPkLynxWidget.a.getWidth(), feedPkLynxWidget.a.getHeight());
            feedPkLynxWidget.LJFF(feedPkLynxWidget.v, layoutParams, feedPkLynxWidget.a, viewMd2);
        }
    }
}
