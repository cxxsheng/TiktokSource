package com.bytedance.android.livesdk.gamesticker.hok;

import X.C0XNL;
import X.C1621630sBy;
import X.C1HQH;
import X.C541610L5w;
import X.C830840Wbn;
import X.C830850Wbo;
import X.C830860Wbp;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HokGameEquipView extends LinearLayout implements C1HQH {
    public final List<C830860Wbp> a;

    @Override // X.C1HQH
    public View getView() {
        return this;
    }

    @Override // X.C1HQH
    public final void LLILLJJLI() {
        setEquipState(null);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gam10.hok.HokGameEquipView", "com_bytedance_android_livesdk_gamesticker_hok_HokGameEquipView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setEquipState(C830850Wbo c830850Wbo) {
        String str;
        if (c830850Wbo != null) {
            if (c830850Wbo.LIZ() != 0) {
                if (((ArrayList) this.a).size() == 0) {
                    long jLIZ = c830850Wbo.LIZ();
                    for (long j = 0; j < jLIZ; j++) {
                        SmartImageView smartImageView = new SmartImageView(getContext());
                        ((ArrayList) this.a).add(new C830860Wbp(smartImageView));
                    }
                }
                ArrayList arrayList = new ArrayList();
                List<C830840Wbn> listLIZIZ = c830850Wbo.LIZIZ();
                if (listLIZIZ == null) {
                    listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator<C830840Wbn> it = listLIZIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C830840Wbn next = it.next();
                    int iLIZ = (int) next.LIZ();
                    for (int i = 0; i < iLIZ; i++) {
                        String strLIZIZ = next.LIZIZ();
                        if (strLIZIZ != null) {
                            arrayList.add(strLIZIZ);
                        }
                    }
                }
                int size = ((ArrayList) this.a).size();
                for (int i2 = 0; i2 < size; i2++) {
                    C830860Wbp c830860Wbp = (C830860Wbp) ((ArrayList) this.a).get(i2);
                    if (i2 >= arrayList.size()) {
                        str = null;
                    } else {
                        str = (String) arrayList.get(i2);
                    }
                    c830860Wbp.getClass();
                    if (str == null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f08681f);
                        lightenImageRequestBuilderLoad.with(c830860Wbp.LIZ.getContext());
                        lightenImageRequestBuilderLoad.into(c830860Wbp.LIZ);
                        lightenImageRequestBuilderLoad.callerId("game_sticker");
                        lightenImageRequestBuilderLoad.display();
                        c830860Wbp.LIZ.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08681f));
                    } else if (str.length() > 0) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(str);
                        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                        builderNewBuilder.roundAsCircle(true);
                        lightenImageRequestBuilderLoad2.circle(builderNewBuilder.build());
                        lightenImageRequestBuilderLoad2.with(c830860Wbp.LIZ.getContext());
                        lightenImageRequestBuilderLoad2.into(c830860Wbp.LIZ);
                        lightenImageRequestBuilderLoad2.callerId("game_sticker");
                        lightenImageRequestBuilderLoad2.placeholder(R.drawable.__res_0x7f08681f);
                        lightenImageRequestBuilderLoad2.display(new C541610L5w("equip_icon"));
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(R.drawable.__res_0x7f08681f);
                        lightenImageRequestBuilderLoad3.with(c830860Wbp.LIZ.getContext());
                        lightenImageRequestBuilderLoad3.into(c830860Wbp.LIZ);
                        lightenImageRequestBuilderLoad3.callerId("game_sticker");
                        lightenImageRequestBuilderLoad3.display();
                        c830860Wbp.LIZ.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08681f));
                    }
                }
                if (getChildCount() == 0) {
                    int size2 = ((ArrayList) this.a).size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C1621630sBy.LIZJ(20.0f), C1621630sBy.LIZJ(20.0f));
                        float f = 2.0f;
                        layoutParams.leftMargin = C1621630sBy.LIZJ(2.0f);
                        if (i3 == ((ArrayList) this.a).size() - 1) {
                            f = 12.0f;
                        }
                        layoutParams.rightMargin = C1621630sBy.LIZJ(f);
                        layoutParams.gravity = 16;
                        addView(((C830860Wbp) ((ArrayList) this.a).get(i3)).LIZ, layoutParams);
                    }
                }
                setVisibility(0);
                return;
            }
        }
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HokGameEquipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
    }
}
