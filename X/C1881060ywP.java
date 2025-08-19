package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.product.ProductContent;
import com.ss.android.ugc.aweme.enterprise.messagecard.view.product.vm.EnterpriseProductListRepository;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0ywP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881060ywP extends AbstractC1707290uQ8 {
    public EnterpriseProductListRepository b;
    public RecyclerView c;
    public C1881110ywU d;
    public final Map<String, Boolean> e;

    @Override // X.AbstractC1707290uQ8
    public final void D1() throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0fc6, this, true);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qmu);
        this.c = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        EnterpriseProductListRepository enterpriseProductListRepository = new EnterpriseProductListRepository();
        this.b = enterpriseProductListRepository;
        MutableLiveData<AbstractC1881090ywS<List<ProductContent>, List<ProductContent>>> mutableLiveData = enterpriseProductListRepository.LIZJ;
        if (mutableLiveData != null) {
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe((LifecycleOwner) context, new C863703Iy(new ALambdaS921S0100000_37(this, 364)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1881060ywP(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new LinkedHashMap();
    }

    @Override // X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.pro14.EnterpriseProductListView", "com_ss_android_ugc_aweme_enterprise_messagecard_view_product_EnterpriseProductListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC1707290uQ8
    public final void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) {
        String uuid;
        Map<String, Boolean> map;
        String str;
        AbstractC1881090ywS<List<ProductContent>, List<ProductContent>> value;
        C1881070ywQ c1881070ywQ;
        List list;
        MutableLiveData<AbstractC1881090ywS<List<ProductContent>, List<ProductContent>>> mutableLiveData;
        Map<String, String> localExt;
        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
        EnterpriseProductListRepository enterpriseProductListRepository = this.b;
        String uuid2 = null;
        c1881110ywU = null;
        c1881110ywU = null;
        C1881110ywU c1881110ywU = null;
        if (enterpriseProductListRepository != null) {
            Type type = new TypeToken<List<ProductContent>>() { // from class: X.0ywO
            }.getType();
            if (message != null && (localExt = message.getLocalExt()) != null && StringUtilKt.isNotNullOrEmpty(localExt.get("product_list"))) {
                str = localExt.get("product_list");
            } else {
                str = null;
            }
            try {
                Object objFromJson = GsonUtil.getGson().fromJson(str, type);
                Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.enterprise.messagecard.model.product.ProductContent>");
                List listAsMutableList = TypeIntrinsics.asMutableList(objFromJson);
                if (listAsMutableList != null && !listAsMutableList.isEmpty()) {
                    enterpriseProductListRepository.LIZJ.setValue(new C1881070ywQ(listAsMutableList));
                    EnterpriseProductListRepository enterpriseProductListRepository2 = this.b;
                    if (enterpriseProductListRepository2 != null && (mutableLiveData = enterpriseProductListRepository2.LIZJ) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    if ((value instanceof C1881070ywQ) && (c1881070ywQ = (C1881070ywQ) value) != null && (list = (List) c1881070ywQ.LIZIZ) != null) {
                        c1881110ywU = new C1881110ywU(message, list, false, enterpriseMessageCardAction);
                    }
                    this.d = c1881110ywU;
                    RecyclerView recyclerView = this.c;
                    if (recyclerView != null) {
                        recyclerView.setAdapter(c1881110ywU);
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.pro14.vm.ent45", "glocext1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Intrinsics.checkNotNull(abstractC575740MbJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.enterprise.messagecard.model.product.EnterpriseProductListContent");
        C1704970uMO c1704970uMO = (C1704970uMO) abstractC575740MbJ;
        List<ProductContent> list2 = c1704970uMO.LIZ;
        if (list2 != null) {
            int size = list2.size();
            Map<String, Boolean> map2 = this.e;
            if (map2 != null) {
                if (message != null) {
                    uuid2 = message.getUuid();
                }
                if (Intrinsics.areEqual(((LinkedHashMap) map2).get(uuid2), Boolean.TRUE)) {
                    return;
                }
            }
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(new ProductContent(null, null, null, null, null, null, null));
            }
            C1881110ywU c1881110ywU2 = new C1881110ywU(message, arrayList, true, enterpriseMessageCardAction);
            this.d = c1881110ywU2;
            RecyclerView recyclerView2 = this.c;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(c1881110ywU2);
            }
            if (message != null && (uuid = message.getUuid()) != null && (map = this.e) != null) {
                map.put(uuid, Boolean.TRUE);
            }
            EnterpriseProductListRepository enterpriseProductListRepository3 = this.b;
            if (enterpriseProductListRepository3 != null) {
                enterpriseProductListRepository3.LIZ(message, c1704970uMO);
            }
        }
    }
}
