package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.draft.PublishDraftManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleSnackBarType;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleSnackBarFactory;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TT4, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TT4 implements Function1<Activity, Unit> {
    public final AwemeDraft a;
    public final boolean b;

    public final void LIZ(Activity activity) {
        PublishDraftManager.LIZ(this.a.LJJIJIIJI());
        C2268221DjV.LIZ().LJJLL();
        C0TQ4 c0tq4 = C0TQ4.LIZ;
        this.a.LLLLLLZ(57);
        c0tq4.LIZIZ(activity, this.a, new DraftLoadFrom(9, true), null, "re_edit_after_delete");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Activity activity) {
        Object next;
        String string;
        final Activity activity2 = activity;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        if (!activity2.isFinishing() && !activity2.isDestroyed()) {
            if (this.b) {
                LIZ(activity2);
            } else {
                C0TT6 c0tt6 = new C0TT6();
                c0tt6.LIZJ = R.drawable.__res_0x7f082b89;
                AwemeDraft awemeDraft = this.a;
                PublishedEditHelper publishedEditHelper = PublishedEditHelper.LIZ;
                String strLIZIZ = awemeDraft.LIZIZ();
                String str = null;
                if (strLIZIZ == null) {
                    publishedEditHelper.getClass();
                } else {
                    publishedEditHelper.LIZLLL();
                    Map<String, PublishedEditHelper.Record> map = PublishedEditHelper.LIZJ;
                    synchronized (map) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                            if (Intrinsics.areEqual(((PublishedEditHelper.Record) entry.getValue()).getCreationId(), strLIZIZ)) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        Set setEntrySet = linkedHashMap.entrySet();
                        if (setEntrySet != null) {
                            Iterator it = setEntrySet.iterator();
                            if (!it.hasNext()) {
                                next = null;
                            } else {
                                next = it.next();
                                if (it.hasNext()) {
                                    long timestamp = ((PublishedEditHelper.Record) ((Map.Entry) next).getValue()).getTimestamp();
                                    do {
                                        Object next2 = it.next();
                                        long timestamp2 = ((PublishedEditHelper.Record) ((Map.Entry) next2).getValue()).getTimestamp();
                                        if (timestamp < timestamp2) {
                                            next = next2;
                                            timestamp = timestamp2;
                                        }
                                    } while (it.hasNext());
                                }
                            }
                            Map.Entry entry2 = (Map.Entry) next;
                            if (entry2 != null) {
                                str = (String) entry2.getKey();
                            }
                        }
                    }
                }
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
                PublishModel publish = awemeDraft.LJJIJ().getPublish();
                if (publish != null && publish.isFromShortCutPublish() && C21629519e6.LJJJZ(awemeById)) {
                    string = BrandService.INSTANCE.getString("你删除了一个{social_brand}");
                } else {
                    string = "你删除了一个作品";
                }
                c0tt6.LIZLLL = string;
                c0tt6.LJ = "重新编辑";
                c0tt6.LJFF = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper$Action$invoke$snackBarConfig$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        this.this$0.LIZ(activity2);
                        CreativeMonitorExperiment.LJII("item_re_edit_click", (AnonymousClass1) new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper$Action$invoke$snackBarConfig$1$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                EventMapBuilder creativeMobEvent = eventMapBuilder;
                                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                creativeMobEvent.appendParam(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("tab_name", "enter_edit_page")));
                                return Unit.INSTANCE;
                            }
                        });
                        return Unit.INSTANCE;
                    }
                };
                c0tt6.LJI = new C0TTD() { // from class: com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper$Action$invoke$snackBarConfig$1$2
                    @Override // X.C0TTD
                    public final void onHide() {
                    }

                    @Override // X.C0TTD
                    public final void onShow() {
                        CreativeMonitorExperiment.LJII("item_re_edit_show", (PublishedEditHelper$Action$invoke$snackBarConfig$1$2$onShow$1) new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper$Action$invoke$snackBarConfig$1$2$onShow$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                                EventMapBuilder creativeMobEvent = eventMapBuilder;
                                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                                creativeMobEvent.appendParam(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("tab_name", "enter_edit_page")));
                                return Unit.INSTANCE;
                            }
                        });
                    }
                };
                C0TTA c0ttaLIZ = CreativeStyleSnackBarFactory.LIZ(activity2, c0tt6.LIZ(activity2, CreativeStyleSnackBarType.DELETE_POST));
                if (c0ttaLIZ != null) {
                    ((C0TT8) c0ttaLIZ).show();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public C0TT4(AwemeDraft draft, boolean z) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        this.a = draft;
        this.b = z;
    }
}
