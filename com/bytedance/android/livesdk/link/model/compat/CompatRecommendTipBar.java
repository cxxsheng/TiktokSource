package com.bytedance.android.livesdk.link.model.compat;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C267680AUh;
import X.C267690AUi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IPkBarAction;
import com.bytedance.android.livesdk.link.model.IRecommendTipBar;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class CompatRecommendTipBar extends FlexModelBase<IRecommendTipBar> implements IRecommendTipBar, InterfaceC2508409lX, C07WH {
    public static final C267680AUh Companion = new C267680AUh();
    public static final InterfaceC21248117ym<CompatRecommendTipBar> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_countdown;
    public static final InterfaceC21252217zR meta_info_content_tpl;
    public static final InterfaceC21252217zR meta_scheme_url;

    @SerializedName("action")
    public final IPkBarAction action;
    public NullableCachedModelProperty<IPkBarAction> actionDelegate;

    @SerializedName("countdown")
    public final long countDown;

    @SerializedName("info_content_tpl")
    public final String infoContent;

    @SerializedName("scheme_url")
    public final String schemaUrl;
    public long skinType;

    @Override // com.bytedance.android.livesdk.link.model.IRecommendTipBar
    public IPkBarAction getAction() {
        return this.actionDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendTipBar
    public long getCountDown() {
        return ((Long) getDataNode().get(meta_countdown, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendTipBar
    public String getInfoContent() {
        return (String) getDataNode().get(meta_info_content_tpl, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendTipBar
    public String getSchemaUrl() {
        return (String) getDataNode().get(meta_scheme_url, "");
    }

    public final long getSkinType() {
        return this.skinType;
    }

    public static final Type meta_action$_anonymous_() {
        IPkBarAction.Companion.getClass();
        return C267690AUi.LIZLLL;
    }

    public CompatRecommendTipBar() {
        super(IRecommendTipBar.class);
        this.actionDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_action, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("info_content_tpl", 1, c260390A2g, null);
        meta_info_content_tpl = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("countdown", 2, C0A2Z.LIZJ, null);
        meta_countdown = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("action", 3, new C21247617yh("webcast.api.battle.RivalsRecommendResponse.TipBar.Action"), new AObjectS15S0000000_5(963));
        meta_action = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("scheme_url", 4, c260390A2g, null);
        meta_scheme_url = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CompatRecommendTipBar.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.TipBar");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(CompatRecommendTipBar.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setSkinType(long j) {
        this.skinType = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompatRecommendTipBar(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.actionDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_action, null);
        getDataNode().initWith(reader, META);
    }
}
