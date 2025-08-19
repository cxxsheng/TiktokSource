package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabPageType;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.model.SkinConfig;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.annie.MallAnnieFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N99, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N99 extends C582920Mmt {
    public MCTFMiddleware LIZ;
    public C0N6Q LIZIZ;
    public final MutableLiveData<MallCategoryTab> LIZJ;
    public final MutableLiveData<String> LIZLLL;
    public final MutableLiveData<Long> LJ;
    public final MutableLiveData<RefreshType> LJFF;
    public long LJI;
    public SkinConfig LJII;
    public Boolean LJIIIIZZ;
    public String LJIIIZ;

    public final boolean LIZIZ() {
        MallCategoryTab value = this.LIZJ.getValue();
        if (value == null) {
            return false;
        }
        Integer tabContainerType = value.getTabContainerType();
        int type = CategoryTabPageType.WEB.getType();
        if (tabContainerType == null || tabContainerType.intValue() != type) {
            return false;
        }
        return true;
    }

    public final boolean LIZ() {
        String tabId;
        String tabId2;
        MCTFMiddleware mCTFMiddleware;
        MutableLiveData<Boolean> mutableLiveData;
        C0N7R c0n7r;
        C0N6B c0n6bLIZJ;
        MallCategoryTab mallCategoryTabJe;
        MallCategoryTab value = this.LIZJ.getValue();
        if (value == null || (tabId = value.getTabId()) == null || tabId.length() == 0) {
            return false;
        }
        MCTFMiddleware mCTFMiddleware2 = this.LIZ;
        if (mCTFMiddleware2 != null && (c0n7r = mCTFMiddleware2.LIZIZ) != null && (c0n6bLIZJ = c0n7r.LIZJ()) != null && (mallCategoryTabJe = c0n6bLIZJ.je()) != null) {
            tabId2 = mallCategoryTabJe.getTabId();
        } else {
            tabId2 = null;
        }
        if (!Intrinsics.areEqual(tabId2, value.getTabId()) || (mCTFMiddleware = this.LIZ) == null || (mutableLiveData = mCTFMiddleware.LJIILIIL) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067 A[PHI: r0
      0x0067: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v2 java.lang.String), (r0v2 java.lang.String), (r0v6 java.lang.String) binds: [B:6:0x0017, B:8:0x0023, B:10:0x0029, B:25:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r4 = this;
            androidx.lifecycle.MutableLiveData<com.bytedance.android.shopping.api.mall.model.MallCategoryTab> r0 = r4.LIZJ
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.shopping.api.mall.model.MallCategoryTab r1 = (com.bytedance.android.shopping.api.mall.model.MallCategoryTab) r1
            r0 = 0
            if (r1 == 0) goto Lf
            java.lang.String r0 = r1.getLink()
        Lf:
            androidx.lifecycle.MutableLiveData<com.bytedance.android.shopping.api.mall.model.MallCategoryTab> r1 = r4.LIZJ
            java.lang.Object r1 = r1.getValue()
            com.bytedance.android.shopping.api.mall.model.MallCategoryTab r1 = (com.bytedance.android.shopping.api.mall.model.MallCategoryTab) r1
            if (r1 == 0) goto L67
            java.lang.Integer r3 = r1.getTabContainerType()
            com.bytedance.android.shopping.api.mall.categorytab.CategoryTabPageType r1 = com.bytedance.android.shopping.api.mall.categorytab.CategoryTabPageType.LYNX
            int r2 = r1.getType()
            if (r3 == 0) goto L67
            int r1 = r3.intValue()
            if (r1 != r2) goto L67
            if (r0 == 0) goto L71
            int r1 = r0.length()
            if (r1 == 0) goto L4c
            com.bytedance.android.ec.sdk.ECSdk r2 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.IEShoppingService> r1 = com.bytedance.android.shopping.api.IEShoppingService.class
            java.lang.Object r1 = r2.getService(r1)
            com.bytedance.android.shopping.api.IEShoppingService r1 = (com.bytedance.android.shopping.api.IEShoppingService) r1
            if (r1 == 0) goto L72
            com.bytedance.android.shopping.api.HookSchemaResult r1 = r1.hookLiveSchema(r0)
            if (r1 == 0) goto L72
            java.lang.String r1 = r1.getNewSchema()
            if (r1 == 0) goto L72
            r0 = r1
        L4c:
            int r1 = r0.length()
            if (r1 == 0) goto L69
            com.bytedance.android.ec.sdk.ECSdk r2 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.IEShoppingService> r1 = com.bytedance.android.shopping.api.IEShoppingService.class
            java.lang.Object r2 = r2.getService(r1)
            com.bytedance.android.shopping.api.IEShoppingService r2 = (com.bytedance.android.shopping.api.IEShoppingService) r2
            if (r2 == 0) goto L71
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = r2.lynxPrefetch(r0, r1)
        L67:
            if (r0 == 0) goto L71
        L69:
            int r1 = r0.length()
            if (r1 == 0) goto L71
            r4.LJIIIZ = r0
        L71:
            return
        L72:
            if (r0 == 0) goto L71
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N99.LIZJ():void");
    }

    public C0N99(MallAnnieFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZJ = new MutableLiveData<>();
        this.LIZLLL = new MutableLiveData<>();
        this.LJ = new MutableLiveData<>();
        this.LJFF = new MutableLiveData<>();
    }
}
