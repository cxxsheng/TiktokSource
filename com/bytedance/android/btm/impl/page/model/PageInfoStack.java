package com.bytedance.android.btm.impl.page.model;

import X.C2303741Ezh;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.btm.api.cache.ISavable;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS132S1000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class PageInfoStack implements Serializable, ISavable<PageInfoStack> {
    public static final C2303741Ezh Companion = new C2303741Ezh();
    public static final LazySet pageInfoFactory$delegate = new LazySet(AFLambdaS348S0000000_50.get$arr$(156));
    public static final long serialVersionUID = 20211213;
    public final String TAG_CLASS_PREFIX = "PageInfoStack_";
    public final String TAG_ONFEJUMP;
    public boolean isContainer;
    public BtmPageLifecycle.State nativeState;
    public PageProp pageProp;
    public BtmPageLifecycle.State pageState;
    public long resumeElapsedRealtime;
    public LinkedBlockingDeque<PageInfo> stack;
    public Boolean userVisibleHint;

    @Deprecated(message = "")
    public static /* synthetic */ void userVisibleHint$annotations() {
    }

    public final LinkedBlockingDeque<PageInfo> all() {
        return this.stack;
    }

    public final BtmPageLifecycle.State getNativeState() {
        return this.nativeState;
    }

    public final PageProp getPageProp() {
        return this.pageProp;
    }

    public final BtmPageLifecycle.State getPageState() {
        return this.pageState;
    }

    public final long getResumeElapsedRealtime() {
        return this.resumeElapsedRealtime;
    }

    public final Boolean getUserVisibleHint() {
        return this.userVisibleHint;
    }

    public final boolean isContainer() {
        return this.isContainer;
    }

    public final boolean isStackEmpty() {
        return this.stack.isEmpty();
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public String save() {
        return toString();
    }

    public final String getBtmPre() {
        return current().getBtmPre();
    }

    public PageInfoStack() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageInfoStack_");
        sb.append("onFEJump");
        this.TAG_ONFEJUMP = StringBuilderCache.release(sb);
        this.stack = new LinkedBlockingDeque<>();
        BtmPageLifecycle.State state = BtmPageLifecycle.State.INITIALIZED;
        this.nativeState = state;
        this.pageState = state;
    }

    public final PageInfo current() {
        if (!this.stack.isEmpty()) {
            PageInfo last = this.stack.getLast();
            Intrinsics.checkExpressionValueIsNotNull(last, "stack.last");
            return last;
        }
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJIIZ() == 1) {
            synchronized (this) {
                if (this.stack.isEmpty()) {
                    Companion.getClass();
                    PageInfo pageInfoCreate = C2303741Ezh.LIZ().create();
                    this.stack.putLast(pageInfoCreate);
                    ALogger.INSTANCE.btm("PageInfoStack", false, AFLambdaS348S0000000_50.get$arr$(157));
                    return pageInfoCreate;
                }
                PageInfo last2 = this.stack.getLast();
                Intrinsics.checkExpressionValueIsNotNull(last2, "stack.last");
                return last2;
            }
        }
        Companion.getClass();
        PageInfo pageInfoCreate2 = C2303741Ezh.LIZ().create();
        this.stack.putLast(pageInfoCreate2);
        return pageInfoCreate2;
    }

    public String toString() {
        String strSave;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isContainer", this.isContainer);
            jSONObject.put("native_state", this.nativeState);
            jSONObject.put("page_state", this.pageState);
            PageProp pageProp = this.pageProp;
            if (pageProp == null || (strSave = pageProp.save()) == null) {
                strSave = "{}";
            }
            jSONObject.put("page_prop", strSave);
            jSONObject.put("resume_elapsed_realtime", this.resumeElapsedRealtime);
            JSONArray jSONArray = new JSONArray();
            try {
                Iterator<PageInfo> it = this.stack.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().save());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.mo.PageInfoStack", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            }
            jSONObject.put("stack", jSONArray);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.bt.im.pag.mo.PageInfoStack", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…  })\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setContainer(boolean z) {
        this.isContainer = z;
    }

    public final void setNativeState(BtmPageLifecycle.State state) {
        this.nativeState = state;
    }

    public final void setPageProp(PageProp pageProp) {
        this.pageProp = pageProp;
    }

    public final void setPageState(BtmPageLifecycle.State state) {
        this.pageState = state;
    }

    public final void setResumeElapsedRealtime(long j) {
        this.resumeElapsedRealtime = j;
    }

    public final void setUserVisibleHint(Boolean bool) {
        this.userVisibleHint = bool;
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public /* bridge */ /* synthetic */ PageInfoStack parse(String str) {
        parse(str);
        return this;
    }

    public final boolean contains(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Iterator<PageInfo> it = this.stack.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getBtmPre(), str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.btm.api.cache.ISavable
    public PageInfoStack parse(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.isContainer = jSONObject.optBoolean("isContainer");
            String strOptString = jSONObject.optString("native_state");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(\"native_state\")");
            this.nativeState = BtmPageLifecycle.State.valueOf(strOptString);
            String strOptString2 = jSONObject.optString("page_state");
            Intrinsics.checkExpressionValueIsNotNull(strOptString2, "jsonObject.optString(\"page_state\")");
            this.pageState = BtmPageLifecycle.State.valueOf(strOptString2);
            PageProp pageProp = new PageProp("", true, false, false, null);
            String strOptString3 = jSONObject.optString("page_prop");
            Intrinsics.checkExpressionValueIsNotNull(strOptString3, "jsonObject.optString(\"page_prop\")");
            pageProp.parse(strOptString3);
            this.pageProp = pageProp;
            this.resumeElapsedRealtime = jSONObject.optLong("resume_elapsed_realtime");
            LinkedBlockingDeque<PageInfo> linkedBlockingDeque = new LinkedBlockingDeque<>();
            try {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "stack");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    Companion.getClass();
                    PageInfo pageInfoCreate = C2303741Ezh.LIZ().create();
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    Intrinsics.checkExpressionValueIsNotNull(string, "stackArray.getString(index)");
                    pageInfoCreate.parse(string);
                    linkedBlockingDeque.add(pageInfoCreate);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.mo.PageInfoStack", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            }
            this.stack = linkedBlockingDeque;
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.pag.mo.PageInfoStack", "pa", "java/lang/Exception", ProfileManager.VERSION);
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "PageInfoStack#parse", null, e, false, 20, null);
            return this;
        }
    }

    public final void onFEJump(Object obj, final String str, final boolean z, String str2) throws InterruptedException {
        boolean singleton;
        boolean reuse;
        final String name = obj.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmPage(this.TAG_ONFEJUMP, false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.page.model.PageInfoStack.onFEJump.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("page : ");
                sb.append(name);
                sb.append('\n');
                sb.append("newPageBtm: ");
                sb.append(str);
                sb.append(", back: ");
                sb.append(z);
                sb.append(", ");
                sb.append("stack: ");
                sb.append(PageInfoStack.this.stack.size());
                return StringBuilderCache.release(sb);
            }
        });
        boolean auto = true;
        if (z && this.stack.size() == 1) {
            aLogger.btmPage(this.TAG_ONFEJUMP, false, new ALambdaS132S1000000_39(name, 6));
            return;
        }
        boolean z2 = BtmPageLifecycleCallbackV2.LIZ;
        BtmPageLifecycleCallbackV2.LIZLLL(obj, this, PauseFuncOrigin.HybridJump);
        if (z && this.stack.size() > 1) {
            this.stack.removeLast();
        } else {
            Companion.getClass();
            PageInfo pageInfoCreate = C2303741Ezh.LIZ().create();
            PageProp pageProp = this.pageProp;
            if (pageProp != null) {
                auto = pageProp.getAuto();
            }
            PageProp pageProp2 = this.pageProp;
            if (pageProp2 != null) {
                singleton = pageProp2.getSingleton();
            } else {
                singleton = false;
            }
            PageProp pageProp3 = this.pageProp;
            if (pageProp3 != null) {
                reuse = pageProp3.getReuse();
            } else {
                reuse = false;
            }
            pageInfoCreate.setProp(new PageProp(str, auto, singleton, reuse, str2), obj, this);
            this.stack.putLast(pageInfoCreate);
        }
        BtmPageLifecycleCallbackV2.LJ(obj, this, ResumeFuncOrigin.HybridRegister);
    }
}
