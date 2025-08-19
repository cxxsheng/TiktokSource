package com.bytedance.android.ec.common.api.jump.model;

import X.AbstractC623850OSe;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class PageParams extends AbsBaseParams implements IEntranceInfo, IAddToCartEntranceInfo {
    public final String a;
    public final String b;
    public final EcomEntranceForm c;
    public final AbstractC623850OSe d;
    public final String e;
    public final JSONObject f;
    public final JSONObject g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageParams)) {
            return false;
        }
        PageParams pageParams = (PageParams) obj;
        return Intrinsics.areEqual(this.a, pageParams.a) && Intrinsics.areEqual(this.b, pageParams.b) && Intrinsics.areEqual(this.c, pageParams.c) && Intrinsics.areEqual(this.d, pageParams.d) && Intrinsics.areEqual(this.e, pageParams.e) && Intrinsics.areEqual(this.f, pageParams.f) && Intrinsics.areEqual(this.g, pageParams.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        JSONObject jSONObject = this.f;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.g;
        return iHashCode4 + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageParams(btm=");
        sb.append(this.a);
        sb.append(", btmPageId=");
        sb.append(this.b);
        sb.append(", ecomEntranceForm=");
        sb.append(this.c);
        sb.append(", sourcePage=");
        sb.append(this.d);
        sb.append(", newSourceType=");
        sb.append(this.e);
        sb.append(", customEntranceInfo=");
        sb.append(this.f);
        sb.append(", customAddToCartEntranceInfo=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtm() {
        return this.a;
    }

    public final String getBtmPageId() {
        return this.b;
    }

    public final EcomEntranceForm getEcomEntranceForm() {
        return this.c;
    }

    public final String getNewSourceType() {
        return this.e;
    }

    @Override // com.bytedance.android.ec.common.api.jump.model.IAddToCartEntranceInfo
    public final JSONObject addToCartEntranceInfo() {
        JSONObject jSONObject = this.g;
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    @Override // com.bytedance.android.ec.common.api.jump.model.IEntranceInfo
    public final JSONObject entranceInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("carrier_type", this.c.getValue());
            JSONObject jSONObject2 = this.f;
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.api.ju.mo.PageParams", "enti", "org/json/JSONException", ProfileManager.VERSION);
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
        }
        return jSONObject;
    }

    public static final class Factory implements AbsBaseParams.Factory {
        public final String LIZ;
        public final String LIZIZ;
        public final EcomEntranceForm LIZJ;
        public final AbstractC623850OSe LIZLLL;
        public final String LJ;
        public final JSONObject LJFF;
        public final JSONObject LJI;

        @Override // com.bytedance.android.ec.common.api.jump.model.AbsBaseParams.Factory
        public final <T extends AbsBaseParams> T create(KClass<T> modelClass) throws IllegalAccessException, InstantiationException {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            if (Intrinsics.areEqual(modelClass, Reflection.getOrCreateKotlinClass(PageParams.class))) {
                return new PageParams(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI);
            }
            Object objNewInstance = JvmClassMappingKt.getJavaClass((KClass) modelClass).newInstance();
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            return (T) objNewInstance;
        }

        public Factory(String str, String str2, EcomEntranceForm ecomEntranceForm, AbstractC623850OSe sourcePage, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
            Intrinsics.checkNotNullParameter(ecomEntranceForm, "ecomEntranceForm");
            Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = ecomEntranceForm;
            this.LIZLLL = sourcePage;
            this.LJ = str3;
            this.LJFF = jSONObject;
            this.LJI = jSONObject2;
        }

        public /* synthetic */ Factory(String str, String str2, EcomEntranceForm ecomEntranceForm, AbstractC623850OSe abstractC623850OSe, String str3, JSONObject jSONObject, JSONObject jSONObject2, int i) {
            this(str, str2, ecomEntranceForm, abstractC623850OSe, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : jSONObject, (i & 64) == 0 ? jSONObject2 : null);
        }
    }

    public PageParams(String str, String str2, EcomEntranceForm ecomEntranceForm, AbstractC623850OSe sourcePage, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(ecomEntranceForm, "ecomEntranceForm");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        this.a = str;
        this.b = str2;
        this.c = ecomEntranceForm;
        this.d = sourcePage;
        this.e = str3;
        this.f = jSONObject;
        this.g = jSONObject2;
    }
}
