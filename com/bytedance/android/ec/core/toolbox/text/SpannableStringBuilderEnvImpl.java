package com.bytedance.android.ec.core.toolbox.text;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SpannableStringBuilderEnvImpl implements SpannableStringBuilderEnv {
    public final SpannableStringBuilder LIZ;

    @Override // com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv
    public final SpannableStringBuilderEnvImpl LIZLLL() {
        this.LIZ.append('x');
        return this;
    }

    public SpannedString buildSpannableString() {
        return new SpannedString(this.LIZ);
    }

    public SpannableStringBuilderEnvImpl(SpannableStringBuilder target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
    }

    @Override // com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv
    public final SpannableStringBuilderEnvImpl LIZ(Function1 builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        LIZIZ(new StyleSpan(2), builderAction);
        return this;
    }

    @Override // com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv
    public final SpannableStringBuilderEnv append(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ.append(text);
        return this;
    }

    public final SpannableStringBuilderEnvImpl LJ(int i, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        LIZIZ(new AbsoluteSizeSpan(i, true), builderAction);
        return this;
    }

    @Override // com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv
    public final SpannableStringBuilderEnv color(int i, Function1<? super SpannableStringBuilderEnv, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        LIZIZ(new ForegroundColorSpan(i), builderAction);
        return this;
    }

    @Override // com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv
    public final SpannableStringBuilderEnvImpl LIZIZ(Object span, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        int length = this.LIZ.length();
        builderAction.invoke(this);
        SpannableStringBuilder spannableStringBuilder = this.LIZ;
        spannableStringBuilder.setSpan(span, length, spannableStringBuilder.length(), 17);
        return this;
    }

    @Override // com.bytedance.android.ec.core.toolbox.text.SpannableStringBuilderEnv
    public final SpannableStringBuilderEnvImpl LIZJ(int i, int i2, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        LIZIZ(new SpaceSpan(i, i2), builderAction);
        return this;
    }
}
