package X;

import android.app.Application;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleButton;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleContent;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondGuideTipVO;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0bba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984030bba implements C05CK {
    public final InterfaceC973680bKt LIZ;
    public InterfaceC983990bbW LIZIZ;
    public ElementGuideBubbleStruct LIZJ;
    public C1466205hp LIZLLL;
    public final C978470bSc LJ;
    public final RunnableC984070bbe LJFF;
    public final RunnableC980640bW7 LJI;

    @Override // X.C05CK
    public final void LIZ(ElementGuideBubbleStruct bubble) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        LJFF(bubble, false);
    }

    @Override // X.C05CK
    public final void LIZJ(ElementGuideBubbleStruct bubble) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        LJFF(bubble, true);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0bbe] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0bW7] */
    public C984030bba(InterfaceC973680bKt pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.LIZ = pageContext;
        this.LJ = new C978470bSc("groupon_top_tool_bubble", NearbyBaseMonitorType.REPORT_TEA);
        this.LJFF = new Runnable() { // from class: X.0bbe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C984030bba c984030bba = this.a;
                ElementGuideBubbleStruct elementGuideBubbleStruct = c984030bba.LIZJ;
                if (elementGuideBubbleStruct != null) {
                    C983970bbU.LJ(c984030bba.LIZ.getPageType(), c984030bba.LJ, elementGuideBubbleStruct, "auto_dismiss");
                }
                this.a.LIZLLL("auto");
            }
        };
        this.LJI = new Runnable() { // from class: X.0bW7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C984030bba c984030bba = this.a;
                ElementGuideBubbleStruct elementGuideBubbleStruct = c984030bba.LIZJ;
                if (elementGuideBubbleStruct == null) {
                    return;
                }
                C1B2O fragment = c984030bba.LIZ.getFragment();
                if (C978920bTL.LIZJ(fragment) && fragment != null) {
                    C984030bba c984030bba2 = this.a;
                    C984000bbX c984000bbXLIZ = C978300bSL.LIZ(fragment);
                    c984000bbXLIZ.a = c984030bba2.LIZ.getPageType();
                    C635702Tg.LIZ(c984000bbXLIZ.f, elementGuideBubbleStruct);
                }
            }
        };
    }

    @Override // X.C05CK
    public final void LIZIZ(ElementGuideBubbleStruct bubble) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        InterfaceC983990bbW interfaceC983990bbW = this.LIZIZ;
        if (interfaceC983990bbW != null) {
            interfaceC983990bbW.LIZIZ(bubble);
        }
        LJI(bubble, ImpressionData.Type.CLOSE);
        C983970bbU.LIZIZ(this.LIZ.getPageType(), bubble, "close");
        C983970bbU.LJ(this.LIZ.getPageType(), this.LJ, bubble, "close");
        LIZLLL("close");
    }

    public final void LIZLLL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1466205hp c1466205hp = this.LIZLLL;
        if (c1466205hp != null) {
            c1466205hp.getView();
            TimonTransmit.android_view_View_removeCallbacks(c1466205hp, this.LJFF);
        }
        ElementGuideBubbleStruct elementGuideBubbleStruct = this.LIZJ;
        if (elementGuideBubbleStruct != null) {
            C983970bbU.LIZJ(this.LIZ.getPageType(), elementGuideBubbleStruct, reason);
            InterfaceC983990bbW interfaceC983990bbW = this.LIZIZ;
            if (interfaceC983990bbW != null) {
                interfaceC983990bbW.LIZLLL(elementGuideBubbleStruct);
            }
        }
        this.LIZJ = null;
        this.LIZIZ = null;
    }

    public final void LJI(ElementGuideBubbleStruct elementGuideBubbleStruct, ImpressionData.Type type) {
        Boolean boolValueOf;
        String objectType;
        String objectSvrData;
        List<String> actions;
        FrequencyInfo frequencyData = elementGuideBubbleStruct.getFrequencyData();
        String objectIndex = null;
        if (frequencyData != null && (actions = frequencyData.getActions()) != null) {
            String lowerCase = type.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolValueOf = Boolean.valueOf(actions.contains(lowerCase));
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false)) {
            FrequencyInfo frequencyData2 = elementGuideBubbleStruct.getFrequencyData();
            if (frequencyData2 != null) {
                objectType = frequencyData2.getObjectType();
            } else {
                objectType = null;
            }
            String strLJFF = C547560LSt.LJFF(objectType);
            if (frequencyData2 != null) {
                objectIndex = frequencyData2.getObjectIndex();
            }
            String str = "";
            if (objectIndex == null) {
                objectIndex = "";
            }
            if (frequencyData2 != null && (objectSvrData = frequencyData2.getObjectSvrData()) != null) {
                str = objectSvrData;
            }
            C984160bbn c984160bbnLIZ = C984150bbm.LIZ(new ImpressionData(type, strLJFF, objectIndex, str), 7);
            MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            msgUploadManager.LIZIZ(application, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c984160bbnLIZ.LIZ));
        }
    }

    public final void LJFF(ElementGuideBubbleStruct elementGuideBubbleStruct, boolean z) {
        String jumpUrl;
        Object obj;
        InterfaceC983990bbW interfaceC983990bbW;
        BubbleButton button;
        JsonObject jsonObject = null;
        if (!z || (button = elementGuideBubbleStruct.getButton()) == null || (jumpUrl = button.getJumpUrl()) == null || jumpUrl.length() == 0) {
            jumpUrl = elementGuideBubbleStruct.getJumpUrl();
        }
        HashMap map = new HashMap();
        Map<String, Object> trackParams = elementGuideBubbleStruct.getTrackParams();
        if (trackParams == null || (obj = trackParams.get("entrance_name")) == null) {
            obj = "unknown";
        }
        map.put("life_groupon_entrance_name", obj);
        String strLJ = C1008860cFd.LJ(this.LIZ.getFragment(), "c47327.d482502", map, null, false, 28);
        if (strLJ != null) {
            jsonObject = new JsonObject();
            C978920bTL.LIZLLL(jsonObject, strLJ);
        }
        if (jumpUrl != null && C1009520cGh.LIZ(jumpUrl)) {
            C978910bTK.LIZLLL(jumpUrl, this.LIZ.getPageType(), elementGuideBubbleStruct.getTarget(), jsonObject);
        }
        InterfaceC983990bbW interfaceC983990bbW2 = this.LIZIZ;
        if (interfaceC983990bbW2 != null) {
            interfaceC983990bbW2.LIZIZ(elementGuideBubbleStruct);
        }
        LJI(elementGuideBubbleStruct, ImpressionData.Type.CLICK);
        C983970bbU.LIZIZ(this.LIZ.getPageType(), elementGuideBubbleStruct, "click");
        C983970bbU.LJ(this.LIZ.getPageType(), this.LJ, elementGuideBubbleStruct, "click");
        if (2 == elementGuideBubbleStruct.getBubbleCategory() && (interfaceC983990bbW = this.LIZIZ) != null) {
            interfaceC983990bbW.LJ(elementGuideBubbleStruct);
        }
        LIZLLL("click");
    }

    public final C1466205hp LJ(Context context, DiamondGuideTipVO nodeInfo, View view, C983700bb3 c983700bb3) {
        List<TagDesc> desc;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nodeInfo, "nodeInfo");
        ElementGuideBubbleStruct elementGuideBubbleStructAsElementGuideBubbleStruct = nodeInfo.asElementGuideBubbleStruct();
        C1466205hp c1466205hp = null;
        if (Intrinsics.areEqual(elementGuideBubbleStructAsElementGuideBubbleStruct.getStyle(), "guide_tips")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            BubbleContent content = elementGuideBubbleStructAsElementGuideBubbleStruct.getContent();
            if (content != null && (desc = content.getDesc()) != null && (!(desc instanceof Collection) || !desc.isEmpty())) {
                for (TagDesc tagDesc : desc) {
                    if (tagDesc.getTimestamp() > 0 && tagDesc.getTimestamp() * 1000 < jCurrentTimeMillis) {
                        c983700bb3.LIZJ(elementGuideBubbleStructAsElementGuideBubbleStruct, "count_down_expired");
                        return null;
                    }
                }
            }
            this.LIZJ = elementGuideBubbleStructAsElementGuideBubbleStruct;
            this.LIZIZ = c983700bb3;
            c1466205hp = new C1466205hp(context, view);
            this.LIZLLL = c1466205hp;
            c1466205hp.LIZJ(this, elementGuideBubbleStructAsElementGuideBubbleStruct);
            Integer numValueOf = Integer.valueOf(elementGuideBubbleStructAsElementGuideBubbleStruct.getLiveSeconds());
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                c1466205hp.getView();
                TimonTransmit.android_view_View_postDelayed(c1466205hp, this.LJFF, iIntValue * 1000);
            }
            Integer numValueOf2 = Integer.valueOf(elementGuideBubbleStructAsElementGuideBubbleStruct.getLiveSeconds());
            if (numValueOf2.intValue() <= 0) {
                numValueOf2.intValue();
                c1466205hp.getView();
                TimonTransmit.android_view_View_postDelayed(c1466205hp, this.LJI, 5000L);
            }
            c1466205hp.j = new ALambdaS548S0200000_23(c1466205hp, this, 3);
        }
        return c1466205hp;
    }
}
