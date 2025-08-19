package com.bytedance.android.ad.sheo.components;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.utils.SHUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHTextComponent extends SHComponent<TextView> {
    @Override // com.bytedance.android.ad.sheo.SHComponent
    public TextView createView() {
        TextView textView = new TextView(getMContext());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        return textView;
    }

    @Override // com.bytedance.android.ad.sheo.SHComponent
    public void renderSelf() {
        super.renderSelf();
        getMView().setText(getStringProperties()[3]);
        TextView mView = getMView();
        SHUtils sHUtils = SHUtils.INSTANCE;
        mView.setTextColor(sHUtils.parseColor(getStringProperties()[4], ViewCompat.MEASURED_STATE_MASK));
        getMView().setTextSize(getFloatProperties()[24]);
        getMView().setTextAlignment(sHUtils.parseAlignment(getIntProperties()[2]));
        float f = getFloatProperties()[26];
        if (f != 0.0f) {
            getMView().setLetterSpacing(f / 20.0f);
        }
        float f2 = getFloatProperties()[25];
        if (f2 != 0.0f) {
            getMView().setLineSpacing(f2, 1.0f);
        }
        if (getIntProperties()[1] > 4) {
            getMView().getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
            getMView().getPaint().setStrokeWidth(((r3 * 100) - 400.0f) / 300.0f);
        }
        int i = getIntProperties()[0];
        if (i > 0) {
            getMView().setMaxLines(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHTextComponent(Context mContext, SHEngine engine) {
        super(mContext, engine);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(engine, "engine");
    }
}
