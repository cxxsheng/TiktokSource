package com.bytedance.android.ecom.arch.slice.render.widget.span;

import X.C321030CbS;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes53.dex */
public final class SlcClickableSpan extends ClickableSpan {
    public final BaseSlcViewManager<?> a;
    public final IAction b;
    public final SlcBindInfo c;
    public final C321030CbS d;
    public final IAction e;
    public final Map<String, Object> f;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        IAction iAction = this.b;
        if (iAction != null) {
            BaseSlcViewManager<?> baseSlcViewManager = this.a;
            SlcViewExtensionsKt.LJ(baseSlcViewManager, iAction, baseSlcViewManager.getView(), this.a, new ALambdaS838S0100000_7(this, 129), null);
        }
    }

    public SlcClickableSpan(BaseSlcViewManager<?> baseSlcViewManager, IAction iAction, SlcBindInfo slcBindInfo, C321030CbS c321030CbS, IAction iAction2, Map<String, ? extends Object> map) {
        this.a = baseSlcViewManager;
        this.b = iAction;
        this.c = slcBindInfo;
        this.d = c321030CbS;
        this.e = iAction2;
        this.f = map;
    }
}
