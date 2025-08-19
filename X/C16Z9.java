package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Z9, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16Z9 extends PublishGeneralAnchorSettingItem {
    public AnchorPublishStruct r;

    public final void setOnWindowVisibilityChangedListener(InterfaceC20839616Zz l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    public final void LJI() {
        setDrawableRight(R.drawable.__res_0x7f08345e);
        setTagText("");
        setSubtitle("");
        setLabelText("");
        setSingleLine(true);
        AnchorPublishStruct anchorPublishStruct = this.r;
        if (anchorPublishStruct != null) {
            setTitle(TextUtils.concat(getContext().getString(R.string.__res_0x7f1116e4), anchorPublishStruct.getTitle()).toString());
            String strLJ = anchorPublishStruct.LJ();
            if (strLJ != null) {
                if (Intrinsics.areEqual("star_order", anchorPublishStruct.LIZJ())) {
                    setLabelText(strLJ);
                } else {
                    setSubtitle(strLJ);
                }
            }
            FrescoHelper.LJIIJJI(anchorPublishStruct.LJI(), getLeftDrawableView());
            String strLJ2 = anchorPublishStruct.LJ();
            if (strLJ2 != null) {
                setSubtitle(strLJ2);
            }
        }
        LIZJ();
    }

    public C16Z9(Context context) {
        super(context);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.goo.pu.EditGoodsAnchorSettingItem", "com_ss_android_ugc_aweme_poi_anchor_goods_publish_EditGoodsAnchorSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        String string = null;
        if (this.q) {
            TextView titleText = getTitleText();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) getTitleText().getText());
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f112353);
            }
            sb.append(string);
            titleText.setContentDescription(StringBuilderCache.release(sb));
            return;
        }
        TextView titleText2 = getTitleText();
        Context context2 = getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f11234d);
        }
        titleText2.setContentDescription(string);
    }
}
