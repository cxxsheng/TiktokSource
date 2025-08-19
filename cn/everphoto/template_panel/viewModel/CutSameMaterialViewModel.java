package cn.everphoto.template_panel.viewModel;

import X.BinderC1113630eyc;
import X.C1113650eye;
import X.C1377740lqb;
import X.C1377850lqm;
import X.C1377920lqt;
import X.InterfaceC1097720eYx;
import X.InterfaceC1377840lql;
import android.content.Intent;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import cn.everphohto.template_base.adapter.VideoListAdapter;
import cn.everphoto.template_panel.fragment.CutSameMaterialFragment;
import cn.everphoto.template_panel.helper.TextEditManager;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import com.bytedance.ies.cutsameconsumer.templatemodel.TextSegment;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS343S0300000_25;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes24.dex */
public final class CutSameMaterialViewModel extends ViewModel {
    public static final /* synthetic */ int E = 0;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> A;
    public final MutableLiveData B;
    public Function0<Unit> C;
    public Function0<Unit> D;
    public CutSource a;
    public Intent b;
    public List<MediaItem> c;
    public List<TextItem> d;
    public InterfaceC1377840lql e;
    public final SparseArray<MediaItem> f = new SparseArray<>();
    public List<MediaItem> g = new ArrayList();
    public List<TextItem> h = new ArrayList();
    public List<TextItem> i = new ArrayList();
    public boolean j;
    public boolean k;
    public C1377740lqb l;

    /* renamed from: m, reason: collision with root package name */
    public TextEditManager f5118m;
    public VideoListAdapter n;
    public final MutableLiveData<Pair<Boolean, Long>> o;
    public final MutableLiveData p;
    public final MutableLiveData<Boolean> q;
    public final MutableLiveData r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData f5119t;
    public final MutableLiveData<List<TextSegment>> u;
    public final MutableLiveData v;
    public final MutableLiveData<List<MediaItem>> w;
    public final MutableLiveData x;
    public final MutableLiveData<MediaItem> y;
    public final MutableLiveData z;

    public final Intent Zk1() {
        Intent intent = this.b;
        if (intent != null) {
            return intent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pickerIntent");
        return null;
    }

    public final List<MediaItem> al1() {
        List<MediaItem> list = this.c;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("savedMediaList");
        return null;
    }

    public final List<TextItem> bl1() {
        List<TextItem> list = this.d;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("savedTextList");
        return null;
    }

    public final List<String> Yk1() {
        List<TextItem> list = this.h;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextItem) it.next()).getText());
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final void el1() {
        this.q.setValue(Boolean.TRUE);
        this.s.setValue(Boolean.valueOf(!this.i.isEmpty()));
        this.u.setValue(C1113650eye.LIZIZ(this.i));
    }

    public CutSameMaterialViewModel() {
        MutableLiveData<Pair<Boolean, Long>> mutableLiveData = new MutableLiveData<>();
        this.o = mutableLiveData;
        this.p = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.q = mutableLiveData2;
        this.r = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.s = mutableLiveData3;
        this.f5119t = mutableLiveData3;
        MutableLiveData<List<TextSegment>> mutableLiveData4 = new MutableLiveData<>();
        this.u = mutableLiveData4;
        this.v = mutableLiveData4;
        MutableLiveData<List<MediaItem>> mutableLiveData5 = new MutableLiveData<>();
        this.w = mutableLiveData5;
        this.x = mutableLiveData5;
        MutableLiveData<MediaItem> mutableLiveData6 = new MutableLiveData<>();
        this.y = mutableLiveData6;
        this.z = mutableLiveData6;
        MutableLiveData<Triple<Integer, Integer, Intent>> mutableLiveData7 = new MutableLiveData<>();
        this.A = mutableLiveData7;
        this.B = mutableLiveData7;
        this.C = AFLambdaS327S0000000_29.get$arr$(4);
        this.D = AFLambdaS327S0000000_29.get$arr$(3);
    }

    public final void dl1(C1377920lqt config) {
        Intrinsics.checkNotNullParameter(config, "config");
        List<MediaItem> list = config.LJIIJ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((MediaItem) obj).c) {
                    arrayList.add(obj);
                }
            }
            this.g = TypeIntrinsics.asMutableList(arrayList);
        }
        List<TextItem> list2 = config.LJIIJJI;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (((TextItem) obj2).getMutable()) {
                    arrayList2.add(obj2);
                }
            }
            this.i = TypeIntrinsics.asMutableList(arrayList2);
        }
    }

    public final void fl1(CutSameMaterialFragment fragment, RecyclerView materialList, List list, Long l) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(materialList, "materialList");
        Intrinsics.checkNotNullParameter(list, "list");
        C1377740lqb c1377740lqb = this.l;
        if (c1377740lqb != null) {
            VideoListAdapter videoListAdapter = new VideoListAdapter(c1377740lqb, list, new ALambdaS343S0300000_25(this, fragment, l, 0));
            this.n = videoListAdapter;
            materialList.setAdapter(videoListAdapter);
        }
    }

    public final void cl1(FragmentActivity activity, ViewGroup parent, InterfaceC1097720eYx videoPresenter, List<? extends TextSegment> list, final EpTemplateWrapper epTemplateWrapper) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(videoPresenter, "videoPresenter");
        Intrinsics.checkNotNullParameter(list, "list");
        TextEditManager textEditManager = new TextEditManager(activity, parent, videoPresenter);
        textEditManager.LJ = new ALambdaS601S0200000_25(this, videoPresenter, 0);
        textEditManager.LJFF = new ALambdaS860S0100000_29(this, 21);
        final C1377850lqm c1377850lqm = new C1377850lqm(new ALambdaS913S0100000_29(this, 5), new ALambdaS913S0100000_29(this, 6), new ALambdaS913S0100000_29(this, 7), new ALambdaS913S0100000_29(this, 8), new ALambdaS913S0100000_29(this, 9));
        textEditManager.LIZLLL.LJIILLIIL = new BinderC1113630eyc(epTemplateWrapper, c1377850lqm) { // from class: X.0lqn
            public final EpTemplateWrapper c;
            public final C1377850lqm d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("CutSameAccess");
                Intrinsics.checkNotNullParameter(c1377850lqm, "listeners");
                this.c = epTemplateWrapper;
                this.d = c1377850lqm;
            }

            @Override // X.BinderC1113630eyc, com.ss.android.ugc.cut_reportor_interface.ICutReporter
            public final void report(int i, String str, String str2, String str3, String str4, String str5, String str6) {
                Long lValueOf = null;
                switch (i) {
                    case 1011:
                        Function1<Long, Unit> function1 = this.d.LIZ;
                        EpTemplateWrapper epTemplateWrapper2 = this.c;
                        if (epTemplateWrapper2 != null) {
                            lValueOf = Long.valueOf(epTemplateWrapper2.getId());
                        }
                        function1.invoke(lValueOf);
                        break;
                    case 1012:
                        Function1<Long, Unit> function12 = this.d.LIZIZ;
                        EpTemplateWrapper epTemplateWrapper3 = this.c;
                        if (epTemplateWrapper3 != null) {
                            lValueOf = Long.valueOf(epTemplateWrapper3.getId());
                        }
                        function12.invoke(lValueOf);
                        break;
                    case 1013:
                        Function1<Long, Unit> function13 = this.d.LIZJ;
                        EpTemplateWrapper epTemplateWrapper4 = this.c;
                        if (epTemplateWrapper4 != null) {
                            lValueOf = Long.valueOf(epTemplateWrapper4.getId());
                        }
                        function13.invoke(lValueOf);
                        break;
                    case 1014:
                        Function1<Long, Unit> function14 = this.d.LIZLLL;
                        EpTemplateWrapper epTemplateWrapper5 = this.c;
                        if (epTemplateWrapper5 != null) {
                            lValueOf = Long.valueOf(epTemplateWrapper5.getId());
                        }
                        function14.invoke(lValueOf);
                        break;
                    case 1015:
                        Function1<Long, Unit> function15 = this.d.LJ;
                        EpTemplateWrapper epTemplateWrapper6 = this.c;
                        if (epTemplateWrapper6 != null) {
                            lValueOf = Long.valueOf(epTemplateWrapper6.getId());
                        }
                        function15.invoke(lValueOf);
                        break;
                }
            }
        };
        textEditManager.LIZIZ(list);
        this.f5118m = textEditManager;
    }
}
