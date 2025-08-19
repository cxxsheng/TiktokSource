package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.basic.cacheinvalidate.FeedVideoIdBean;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0bZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982620bZJ {
    public final PublishSubject<List<String>> LIZ = PublishSubject.create();
    public Boolean LIZIZ = Boolean.FALSE;
    public final C982630bZK LIZJ = new InterfaceC1056670dUk() { // from class: X.0bZK
        @Override // X.InterfaceC1056670dUk
        public final void LLJJJJJIL(BusinessType businessType, String str) {
            final C982620bZJ c982620bZJ = this.a;
            c982620bZJ.getClass();
            if (!TextUtils.isEmpty(str)) {
                final ArrayList arrayList = new ArrayList();
                try {
                    List list = (List) C09E0.LIZ().fromJson(str, new TypeToken<List<FeedVideoIdBean>>() { // from class: X.0bZL
                    }.getType());
                    if (list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((FeedVideoIdBean) it.next()).id);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.cac12.nea72", "gawids", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cache invalidate json to bean error json: ");
                    sb.append(str);
                    sb.append(" message: ");
                    sb.append(e.getMessage());
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                }
                if (!arrayList.isEmpty()) {
                    Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0cF0
                        @Override // java.lang.Runnable
                        public final void run() {
                            FeedItemList feedItemList;
                            List<Aweme> items;
                            Boolean bool;
                            C982620bZJ c982620bZJ2 = c982620bZJ;
                            List list2 = arrayList;
                            c982620bZJ2.getClass();
                            if (list2 != null && !list2.isEmpty() && (items = (feedItemList = (FeedItemList) C0IJF.LJIIL().LIZLLL(AppContextManager.INSTANCE.getApplicationContext(), "nearby_aweme", FeedItemList.class)).getItems()) != null && !items.isEmpty()) {
                                ArrayList arrayList2 = new ArrayList();
                                boolean z = false;
                                for (Aweme aweme : items) {
                                    if (!list2.isEmpty() && aweme != null) {
                                        Iterator it2 = list2.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (StringUtils.equal((String) it2.next(), aweme.getAid())) {
                                                    bool = Boolean.TRUE;
                                                    break;
                                                }
                                            } else {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                        }
                                    } else {
                                        bool = Boolean.FALSE;
                                    }
                                    if (bool.booleanValue()) {
                                        z = true;
                                    } else {
                                        arrayList2.add(aweme);
                                    }
                                }
                                if (z) {
                                    feedItemList.setItems(arrayList2);
                                    C0IJF.LJIIL().LJIIJ(AppContextManager.INSTANCE.getApplicationContext(), feedItemList, "nearby_aweme");
                                }
                            }
                        }
                    });
                    c982620bZJ.LIZ.onNext(arrayList);
                }
            }
        }
    };
}
