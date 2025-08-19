package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public abstract class AbstractC1467005hx extends SmartImageView implements InterfaceC1467805i5 {
    public TagDesc a;

    public abstract Pair<Integer, Integer> getDefaultImageSize();

    @Override // X.InterfaceC1467805i5
    public void setCountDownProvider(InterfaceC1467405i1 interfaceC1467405i1) {
    }

    @Override // X.InterfaceC1467805i5
    public void setTagViewCallback(InterfaceC1467505i2 interfaceC1467505i2) {
    }

    public final TagDesc getRawData() {
        return this.a;
    }

    public Pair<Integer, Integer> getImageSize() {
        TagDesc tagDesc = this.a;
        if (tagDesc != null && tagDesc.getWidth() > 0 && tagDesc.getHeight() > 0) {
            return new Pair<>(Integer.valueOf(DuxUnitExtensionKt.dp2px(tagDesc.getWidth())), Integer.valueOf(DuxUnitExtensionKt.dp2px(tagDesc.getHeight())));
        }
        return getDefaultImageSize();
    }

    public final void setRawData(TagDesc tagDesc) {
        this.a = tagDesc;
    }

    @Override // X.InterfaceC1467805i5
    public final void LJIJI(TagDesc data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        UrlModel imageUrl = data.getImageUrl();
        if (imageUrl != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(imageUrl));
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(DuxUnitExtensionKt.dp2px(data.getCornerRadius()));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.into(this);
            lightenImageRequestBuilderLoad.display();
        }
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.top3.v.tag12.BaseImageTagView", "com_bytedance_locallife_aweme_groupon_bizmodule_toptools_view_tagview_BaseImageTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1467805i5
    public final void LJIIJ(ViewGroup container, TagDesc data) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(data, "data");
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(getImageSize().getFirst().intValue(), getImageSize().getSecond().intValue());
        marginLayoutParams.setMarginStart(DuxUnitExtensionKt.dp2px(data.getMarginLeft()));
        marginLayoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(data.getMarginRight()));
        container.addView(this, marginLayoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1467005hx(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
