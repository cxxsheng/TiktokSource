package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.router.SearchAiRouterInterceptor;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiLaunchRecordInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0hKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204250hKm extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final AiLaunchRecordInfo a;

    public final void Zk1() {
        if (this.a.getSend()) {
            return;
        }
        this.a.setTs_insert_default_card(System.currentTimeMillis());
    }

    public C1204250hKm() {
        AiLaunchRecordInfo aiLaunchRecordInfo = new AiLaunchRecordInfo(0L, 0L, 0L, 0L, null, null, false, false, false);
        SearchAiRouterInterceptor.Companion.getClass();
        aiLaunchRecordInfo.setTs_start(SearchAiRouterInterceptor.interceptTs);
        this.a = aiLaunchRecordInfo;
    }

    public final void Yk1(final C1202560hI3 c1202560hI3) {
        if (this.a.getSend()) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hKn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String enterFrom;
                String enterMethod;
                boolean z;
                C1202540hI1 c1202540hI1;
                EnterMobParams enterMobParams;
                EnterMobParams enterMobParams2;
                this.a.a.setTs_end(System.currentTimeMillis());
                AiLaunchRecordInfo aiLaunchRecordInfo = this.a.a;
                C1202560hI3 c1202560hI32 = c1202560hI3;
                String str = null;
                if (c1202560hI32 != null && (enterMobParams2 = c1202560hI32.LIZ) != null) {
                    enterFrom = enterMobParams2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                aiLaunchRecordInfo.setEnter_from(enterFrom);
                AiLaunchRecordInfo aiLaunchRecordInfo2 = this.a.a;
                C1202560hI3 c1202560hI33 = c1202560hI3;
                if (c1202560hI33 != null && (enterMobParams = c1202560hI33.LIZ) != null) {
                    enterMethod = enterMobParams.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                aiLaunchRecordInfo2.setEnter_method(enterMethod);
                AiLaunchRecordInfo aiLaunchRecordInfo3 = this.a.a;
                C1202560hI3 c1202560hI34 = c1202560hI3;
                if (c1202560hI34 != null && (c1202540hI1 = c1202560hI34.LIZIZ) != null) {
                    str = c1202540hI1.LIZ;
                }
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                aiLaunchRecordInfo3.setHas_search_keyword(true ^ z);
                this.a.a.send();
            }
        });
    }
}
