package cn.everphoto.template_panel.fragment;

import X.C1112660ex3;
import X.C1112670ex4;
import X.C1149770fuu;
import X.C1377880lqp;
import X.C1377920lqt;
import X.C1377930lqu;
import X.C1378080lr9;
import X.C1378140lrF;
import X.C1395270mIs;
import X.C720670S8o;
import X.C765450Ttc;
import X.InterfaceC1377840lql;
import X.InterfaceC1378070lr8;
import X.InterfaceC1378100lrB;
import X.InterfaceC1378110lrC;
import X.InterfaceC1378120lrD;
import X.InterfaceC1378170lrI;
import Y.ACListenerS53S0100000_16;
import Y.AObjectS144S0100000_4;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.SegmentInfo;
import cn.everphoto.model.TemplateResponseItem;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import cn.everphoto.template_panel.tools.ScrollToCenterLinearLayoutManager;
import cn.everphoto.template_panel.view.TemplateChangeDialog;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS36S0300100_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public class CutSameTemplateFragment extends Fragment implements InterfaceC1378170lrI, InterfaceC1378120lrD {
    public View d;
    public final TransmitHandler j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C1377930lqu f5117m;
    public boolean n;
    public C1112670ex4 o;
    public ViewModelProvider p;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 15));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 17));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 14));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 16));

    public final C1378140lrF AV() {
        return (C1378140lrF) this.h.getValue();
    }

    public final CutSameTemplateViewModel BV() {
        return (CutSameTemplateViewModel) this.f.getValue();
    }

    public final TemplateChangeDialog wV() {
        return (TemplateChangeDialog) this.k.getValue();
    }

    public final CutSameMaterialViewModel xV() {
        return (CutSameMaterialViewModel) this.g.getValue();
    }

    public final C1377880lqp zV() {
        return (C1377880lqp) this.e.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC1378110lrC interfaceC1378110lrC = BV().c;
        if (interfaceC1378110lrC != null) {
            interfaceC1378110lrC.e("CutSameTemplateFragment onDestroy");
        }
        super.onDestroy();
        this.n = false;
        QmiHandler.removeCallbacksAndMessages2(this.j, null);
        BV().f5124t = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.n = false;
        C1112670ex4 c1112670ex4 = this.o;
        if (c1112670ex4 != null) {
            c1112670ex4.LJFF = false;
        }
        ((LinkedHashMap) this.c).clear();
    }

    public CutSameTemplateFragment() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "CutSameTemplateFragment_<init>_mHandler");
        this.j = transmitHandler;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 3));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 0));
    }

    public final void EV() {
        String enterMethod;
        Long lValueOf;
        InterfaceC1377840lql interfaceC1377840lql = BV().l;
        if (interfaceC1377840lql == null || (enterMethod = interfaceC1377840lql.getEnterMethod()) == null) {
            enterMethod = "";
        }
        if (!Intrinsics.areEqual(enterMethod, BV().v)) {
            CutSameTemplateViewModel cutSameTemplateViewModelBV = BV();
            cutSameTemplateViewModelBV.getClass();
            cutSameTemplateViewModelBV.v = enterMethod;
            InterfaceC1377840lql interfaceC1377840lql2 = BV().l;
            if (interfaceC1377840lql2 != null) {
                EpTemplateWrapper epTemplateWrapper = BV().i;
                if (epTemplateWrapper != null) {
                    lValueOf = Long.valueOf(epTemplateWrapper.getId());
                } else {
                    lValueOf = null;
                }
                interfaceC1377840lql2.LJIJJLI(lValueOf);
            }
        }
    }

    public final void vV() {
        InterfaceC1378110lrC interfaceC1378110lrC = BV().c;
        if (interfaceC1378110lrC != null) {
            interfaceC1378110lrC.e("cancelDownload");
        }
        C1112670ex4 c1112670ex4 = this.o;
        if (c1112670ex4 != null) {
            c1112670ex4.LJFF = false;
        }
        zV().cl1(true, false);
        TemplateChangeDialog templateChangeDialogWV = wV();
        if (templateChangeDialogWV != null && templateChangeDialogWV.isShowing()) {
            templateChangeDialogWV.dismiss();
        }
        CutSameTemplateViewModel cutSameTemplateViewModelBV = BV();
        EpTemplateWrapper epTemplateWrapper = cutSameTemplateViewModelBV.h;
        cutSameTemplateViewModelBV.i = epTemplateWrapper;
        cutSameTemplateViewModelBV.fl1(epTemplateWrapper);
        EpTemplateWrapper epTemplateWrapper2 = cutSameTemplateViewModelBV.i;
        if (epTemplateWrapper2 != null) {
            uV(epTemplateWrapper2);
            ((RecyclerView) _$_findCachedViewById(R.id.z_x)).smoothScrollToPosition(AV().LLLLIL(epTemplateWrapper2));
        }
    }

    public final void CV() {
        String title;
        Object obj = null;
        if (!BV().d) {
            CutSameTemplateViewModel cutSameTemplateViewModelBV = BV();
            Iterator<EpTemplateWrapper> it = cutSameTemplateViewModelBV.r.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((EpTemplateWrapper) next).getId() == BV().f) {
                    obj = next;
                    break;
                }
            }
            EpTemplateWrapper epTemplateWrapper = (EpTemplateWrapper) obj;
            if (epTemplateWrapper != null) {
                GV(epTemplateWrapper);
                CutSameTemplateViewModel cutSameTemplateViewModelBV2 = BV();
                cutSameTemplateViewModelBV2.h = epTemplateWrapper;
                cutSameTemplateViewModelBV2.i = epTemplateWrapper;
                cutSameTemplateViewModelBV2.fl1(epTemplateWrapper);
            }
            if (zV().Zk1().LJIIL && zV().Zk1().LJIILIIL.invoke().booleanValue()) {
                cutSameTemplateViewModelBV.el1(getContext(), zV().Zk1());
                return;
            }
            return;
        }
        if (BV().e) {
            _$_findCachedViewById(R.id.z_x).setVisibility(8);
            ((ViewStub) _$_findCachedViewById(R.id.pws)).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.pwx)).setText(requireActivity().getResources().getString(R.string.__res_0x7f11541e));
            CutSameTemplateViewModel cutSameTemplateViewModelBV3 = BV();
            getContext();
            C1377920lqt config = zV().Zk1();
            cutSameTemplateViewModelBV3.getClass();
            Intrinsics.checkNotNullParameter(config, "config");
            return;
        }
        CutSameTemplateViewModel cutSameTemplateViewModelBV4 = BV();
        Context context = getContext();
        C1377920lqt config2 = zV().Zk1();
        cutSameTemplateViewModelBV4.getClass();
        Intrinsics.checkNotNullParameter(config2, "config");
        InterfaceC1378110lrC interfaceC1378110lrC = cutSameTemplateViewModelBV4.c;
        if (interfaceC1378110lrC != null) {
            interfaceC1378110lrC.i("CutSameAccess", "Template list from config");
        }
        ArrayList<EpTemplate> arrayList = config2.LJIIIIZZ;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<EpTemplate> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                EpTemplate next2 = it2.next();
                TemplateResponseItem cutSameInfo = next2.getMergedTemplateItem().getCutSameInfo();
                if (cutSameInfo != null) {
                    title = cutSameInfo.getTitle();
                } else {
                    title = null;
                }
                arrayList2.add(new EpTemplateWrapper(next2, title, false, 0, false, next2.getLogId()));
            }
            cutSameTemplateViewModelBV4.s.clear();
            cutSameTemplateViewModelBV4.s.addAll(arrayList2);
            if (config2.LJ) {
                arrayList2.add(0, cutSameTemplateViewModelBV4.u.getValue());
            }
            Iterator it3 = arrayList2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next3 = it3.next();
                if (((EpTemplateWrapper) next3).getId() == cutSameTemplateViewModelBV4.f) {
                    obj = next3;
                    break;
                }
            }
            EpTemplateWrapper epTemplateWrapper2 = (EpTemplateWrapper) obj;
            if (epTemplateWrapper2 != null) {
                cutSameTemplateViewModelBV4.h = epTemplateWrapper2;
                cutSameTemplateViewModelBV4.i = epTemplateWrapper2;
                cutSameTemplateViewModelBV4.fl1(epTemplateWrapper2);
                epTemplateWrapper2.setSelected(true);
                cutSameTemplateViewModelBV4.g = epTemplateWrapper2;
            }
            cutSameTemplateViewModelBV4.r.clear();
            cutSameTemplateViewModelBV4.r.addAll(arrayList2);
            InterfaceC1377840lql interfaceC1377840lql = cutSameTemplateViewModelBV4.l;
            if (interfaceC1377840lql != null) {
                interfaceC1377840lql.LIZJ();
            }
            cutSameTemplateViewModelBV4.E.setValue(arrayList2);
            if (config2.LJIIL && config2.LJIILIIL.invoke().booleanValue()) {
                cutSameTemplateViewModelBV4.el1(context, config2);
            }
        }
        cutSameTemplateViewModelBV4.d = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.n = true;
    }

    public final void GV(EpTemplateWrapper epTemplateWrapper) {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.z_x);
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(AV().LLLLIL(epTemplateWrapper));
        }
        uV(epTemplateWrapper);
        BV().h = BV().i;
        BV().i = epTemplateWrapper;
        BV().fl1(epTemplateWrapper);
    }

    @Override // X.InterfaceC1378120lrD
    public final void ZS(EpTemplateWrapper templateItem) {
        Intrinsics.checkNotNullParameter(templateItem, "templateItem");
        xV().o.setValue(new Pair<>(Boolean.TRUE, 300L));
        InterfaceC1377840lql interfaceC1377840lql = BV().l;
        if (interfaceC1377840lql != null) {
            interfaceC1377840lql.LJJIFFI(Long.valueOf(templateItem.getId()));
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1378170lrI
    public final void Kv(final EpTemplateWrapper templateItem) {
        Intrinsics.checkNotNullParameter(templateItem, "templateItem");
        EpTemplateWrapper epTemplateWrapper = BV().i;
        if (epTemplateWrapper != null && templateItem.getId() == epTemplateWrapper.getId()) {
            return;
        }
        if (xV().k) {
            InterfaceC1378070lr8 interfaceC1378070lr8Al1 = zV().al1();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            interfaceC1378070lr8Al1.LIZIZ(contextRequireContext, new C1378080lr9(R.string.__res_0x7f118ac4, R.string.__res_0x7f112196), AFLambdaS327S0000000_29.get$arr$(2), new ALambdaS554S0200000_29(this, templateItem, 2));
            return;
        }
        if (templateItem.getId() == -1) {
            GV(templateItem);
            BV().K.setValue(Boolean.TRUE);
        } else {
            this.j.postDelayed(new Runnable() { // from class: X.0lr3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.FV(templateItem);
                }
            }, 0L);
        }
    }

    public final void uV(EpTemplateWrapper epTemplateWrapper) {
        String nickname;
        TemplateResponseItem cutSameInfo;
        User author;
        TemplateResponseItem cutSameInfo2;
        User author2;
        if (epTemplateWrapper == null) {
            return;
        }
        if (epTemplateWrapper.getShowType() == 1) {
            _$_findCachedViewById(R.id.a_q_res_0x7f0a0caa).setVisibility(8);
            return;
        }
        _$_findCachedViewById(R.id.a_q_res_0x7f0a0caa).setVisibility(0);
        TextView textView = (TextView) _$_findCachedViewById(R.id.a_r_res_0x7f0a0cab);
        MergedTemplateItem mergedTemplateItem = epTemplateWrapper.getMergedTemplateItem();
        UrlModel avatarThumb = null;
        if (mergedTemplateItem != null && (cutSameInfo2 = mergedTemplateItem.getCutSameInfo()) != null && (author2 = cutSameInfo2.getAuthor()) != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        textView.setText(nickname);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.a_q_res_0x7f0a0caa);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("作者：");
        sb.append((Object) ((TextView) _$_findCachedViewById(R.id.a_r_res_0x7f0a0cab)).getText());
        view_$_findCachedViewById.setContentDescription(StringBuilderCache.release(sb));
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.a_o_res_0x7f0a0ca8);
        MergedTemplateItem mergedTemplateItem2 = epTemplateWrapper.getMergedTemplateItem();
        if (mergedTemplateItem2 != null && (cutSameInfo = mergedTemplateItem2.getCutSameInfo()) != null && (author = cutSameInfo.getAuthor()) != null) {
            avatarThumb = author.getAvatarThumb();
        }
        AVFrescoHelper.bindImage(simpleDraweeView, avatarThumb);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [cn.everphoto.template_panel.fragment.CutSameTemplateFragment$downloadTemplate$listener$1] */
    public final void FV(final EpTemplateWrapper epTemplateWrapper) {
        InterfaceC1377840lql interfaceC1377840lql;
        MergedTemplateItem mergedTemplateItem;
        TemplateResponseItem cutSameInfo;
        int i;
        C1377930lqu c1377930lqu;
        Object objLIZ;
        CutSameTemplateViewModel cutSameTemplateViewModelBV = BV();
        InterfaceC1378110lrC interfaceC1378110lrC = cutSameTemplateViewModelBV.c;
        if (interfaceC1378110lrC != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select template with id: ");
            sb.append(epTemplateWrapper.getId());
            sb.append(", name: ");
            sb.append(epTemplateWrapper.getTitle());
            sb.append(",isNLETemplate: ");
            sb.append(cutSameTemplateViewModelBV.w.invoke(epTemplateWrapper.getEpTemplate()).booleanValue());
            interfaceC1378110lrC.i("CutSameAccess", StringBuilderCache.release(sb));
        }
        cutSameTemplateViewModelBV.o = System.currentTimeMillis();
        InterfaceC1377840lql interfaceC1377840lql2 = cutSameTemplateViewModelBV.l;
        if (interfaceC1377840lql2 != null) {
            interfaceC1377840lql2.LJIIZILJ(cutSameTemplateViewModelBV.bl1(epTemplateWrapper.getId()), Long.valueOf(epTemplateWrapper.getId()), epTemplateWrapper.getMeta());
        }
        if ((epTemplateWrapper.getId() == cutSameTemplateViewModelBV.f || epTemplateWrapper.getId() == -1) && (interfaceC1377840lql = cutSameTemplateViewModelBV.l) != null) {
            interfaceC1377840lql.LJIIL(Long.valueOf(epTemplateWrapper.getId()));
        }
        zV().cl1(false, false);
        GV(epTemplateWrapper);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1378110lrC interfaceC1378110lrC2 = BV().c;
        if (interfaceC1378110lrC2 != null) {
            interfaceC1378110lrC2.i("CutSameAccess", "start downloading template");
        }
        EpTemplate epTemplate = epTemplateWrapper.getEpTemplate();
        if (epTemplate != null) {
            final long id = epTemplateWrapper.getId();
            EpTemplate epTemplate2 = epTemplateWrapper.getEpTemplate();
            if (epTemplate2 != null && (mergedTemplateItem = epTemplate2.getMergedTemplateItem()) != null && (cutSameInfo = mergedTemplateItem.getCutSameInfo()) != null) {
                final boolean zBooleanValue = BV().w.invoke(epTemplate).booleanValue();
                C1377930lqu c1377930lqu2 = this.f5117m;
                if (c1377930lqu2 != null && (objLIZ = c1377930lqu2.LIZ(id)) != null) {
                    new ArrayList();
                    new ArrayList();
                    C1377930lqu c1377930lqu3 = this.f5117m;
                    if (c1377930lqu3 != null) {
                        Pair pair = (Pair) ((LinkedHashMap) c1377930lqu3.LIZLLL).get(Long.valueOf(id));
                        if (pair != null) {
                            Object first = pair.getFirst();
                            Object second = pair.getSecond();
                            InterfaceC1378110lrC interfaceC1378110lrC3 = BV().c;
                            if (interfaceC1378110lrC3 != null) {
                                interfaceC1378110lrC3.i("CutSameAccess", "play model from cache");
                            }
                            if (zBooleanValue) {
                                BV().cl1((NLETemplateModel) objLIZ, 1);
                            } else {
                                BV().dl1((TemplateModel) objLIZ, 1);
                            }
                            List<SegmentInfo> segmentInfoS = epTemplateWrapper.getSegmentInfoS();
                            ArrayList arrayList = (ArrayList) first;
                            ArrayList arrayList2 = (ArrayList) second;
                            if (segmentInfoS != null && !segmentInfoS.isEmpty() && arrayList != null && !arrayList.isEmpty()) {
                                CutSameMaterialViewModel cutSameMaterialViewModelXV = xV();
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    if (((MediaItem) next).c) {
                                        arrayList3.add(next);
                                    }
                                }
                                List<MediaItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                                cutSameMaterialViewModelXV.getClass();
                                Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
                                cutSameMaterialViewModelXV.g = mutableList;
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    if (((TextItem) next2).getMutable()) {
                                        arrayList4.add(next2);
                                    }
                                }
                                List<TextItem> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
                                Intrinsics.checkNotNullParameter(mutableList2, "<set-?>");
                                cutSameMaterialViewModelXV.h = mutableList2;
                                ArrayList arrayList5 = new ArrayList();
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    Object next3 = it3.next();
                                    if (((TextItem) next3).getMutable()) {
                                        arrayList5.add(next3);
                                    }
                                }
                                List<TextItem> mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList5);
                                Intrinsics.checkNotNullParameter(mutableList3, "<set-?>");
                                cutSameMaterialViewModelXV.i = mutableList3;
                                cutSameMaterialViewModelXV.s.postValue(Boolean.valueOf(!mutableList3.isEmpty()));
                                cutSameMaterialViewModelXV.q.postValue(Boolean.TRUE);
                                return;
                            }
                            return;
                        }
                    }
                    InterfaceC1378110lrC interfaceC1378110lrC4 = BV().c;
                    if (interfaceC1378110lrC4 != null) {
                        interfaceC1378110lrC4.e("has no cache template material");
                    }
                } else {
                    InterfaceC1378110lrC interfaceC1378110lrC5 = BV().c;
                    if (interfaceC1378110lrC5 != null) {
                        interfaceC1378110lrC5.e("has no cache model");
                    }
                }
                final MutableLiveData mutableLiveData = new MutableLiveData();
                this.o = new C1112670ex4(new C1112660ex3() { // from class: cn.everphoto.template_panel.fragment.CutSameTemplateFragment$downloadTemplate$listener$1
                    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onSuccess(NLETemplateModel nLETemplateModel) {
                        super.onSuccess(nLETemplateModel);
                        InterfaceC1378110lrC interfaceC1378110lrC6 = this.LJ.BV().c;
                        if (interfaceC1378110lrC6 != null) {
                            interfaceC1378110lrC6.i("CutSameAccess", "onSuccess ,got nle template model");
                        }
                        C1395270mIs.LIZLLL(0L, new ALambdaS36S0300100_29(this.LJ, (CutSameTemplateFragment) mutableLiveData, (MutableLiveData<Boolean>) nLETemplateModel, (NLETemplateModel) id, 0L));
                    }

                    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.PrepareListener
                    public final void onSuccess(TemplateModel templateModel) {
                        super.onSuccess(templateModel);
                        InterfaceC1378110lrC interfaceC1378110lrC6 = this.LJ.BV().c;
                        if (interfaceC1378110lrC6 != null) {
                            interfaceC1378110lrC6.i("CutSameAccess", "onSuccess ,got lv template model");
                        }
                        C1395270mIs.LIZLLL(0L, new ALambdaS36S0300100_29(this.LJ, (CutSameTemplateFragment) mutableLiveData, (MutableLiveData<Boolean>) templateModel, (TemplateModel) id, 1L));
                    }

                    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                    public final void onProgress(final float f, String str) {
                        final CutSameTemplateFragment cutSameTemplateFragment = this.LJ;
                        C1395270mIs.LIZLLL(0L, new Function0<Unit>() { // from class: cn.everphoto.template_panel.fragment.CutSameTemplateFragment$downloadTemplate$listener$1$onProgress$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                TemplateChangeDialog templateChangeDialogWV = cutSameTemplateFragment.wV();
                                if (templateChangeDialogWV != null) {
                                    templateChangeDialogWV.setProgressWithAnimator((int) (f * 90));
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }

                    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
                    public final void onError(final int i2, final String str) {
                        final CutSameTemplateFragment cutSameTemplateFragment = this.LJ;
                        final EpTemplateWrapper epTemplateWrapper2 = epTemplateWrapper;
                        final long j = jCurrentTimeMillis;
                        C1395270mIs.LIZLLL(0L, new Function0<Unit>() { // from class: cn.everphoto.template_panel.fragment.CutSameTemplateFragment$downloadTemplate$listener$1$onError$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                Context context;
                                CutSameTemplateViewModel cutSameTemplateViewModelBV2 = cutSameTemplateFragment.BV();
                                int i3 = i2;
                                String str2 = str;
                                CutSameTemplateFragment cutSameTemplateFragment2 = cutSameTemplateFragment;
                                EpTemplateWrapper epTemplateWrapper3 = epTemplateWrapper2;
                                InterfaceC1378110lrC interfaceC1378110lrC6 = cutSameTemplateViewModelBV2.c;
                                if (interfaceC1378110lrC6 != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("download template error with code: ");
                                    sb2.append(i3);
                                    sb2.append(", msg: ");
                                    sb2.append(str2);
                                    interfaceC1378110lrC6.e(StringBuilderCache.release(sb2));
                                }
                                EpTemplateWrapper epTemplateWrapper4 = cutSameTemplateViewModelBV2.h;
                                cutSameTemplateViewModelBV2.i = epTemplateWrapper4;
                                cutSameTemplateViewModelBV2.fl1(epTemplateWrapper4);
                                EpTemplateWrapper epTemplateWrapper5 = cutSameTemplateViewModelBV2.i;
                                if (epTemplateWrapper5 != null) {
                                    cutSameTemplateFragment2.uV(epTemplateWrapper5);
                                    ((RecyclerView) cutSameTemplateFragment2._$_findCachedViewById(R.id.z_x)).smoothScrollToPosition(cutSameTemplateFragment2.AV().LLLLIL(epTemplateWrapper5));
                                }
                                TemplateChangeDialog templateChangeDialogWV = cutSameTemplateFragment2.wV();
                                if (templateChangeDialogWV != null) {
                                    templateChangeDialogWV.dismiss();
                                }
                                if (epTemplateWrapper3 != null && (context = cutSameTemplateFragment2.getContext()) != null) {
                                    cutSameTemplateFragment2.zV().al1().LIZIZ(context, new C1378080lr9(R.string.__res_0x7f118aaf, R.string.__res_0x7f115427), new ALambdaS860S0100000_29(cutSameTemplateFragment2, 13), new ALambdaS554S0200000_29(cutSameTemplateFragment2, epTemplateWrapper3, 1));
                                }
                                InterfaceC1377840lql interfaceC1377840lql3 = cutSameTemplateFragment.BV().l;
                                String str3 = "";
                                if (interfaceC1377840lql3 != null) {
                                    Long lValueOf = Long.valueOf(epTemplateWrapper2.getId());
                                    int i4 = i2;
                                    String str4 = str;
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    interfaceC1377840lql3.LJIIJJI(lValueOf, 0.0f, i4, str4, System.currentTimeMillis() - j);
                                }
                                InterfaceC1378100lrB interfaceC1378100lrB = cutSameTemplateFragment.BV().f5123m;
                                if (interfaceC1378100lrB != null) {
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - cutSameTemplateFragment.BV().o;
                                    Long lValueOf2 = Long.valueOf(epTemplateWrapper2.getId());
                                    int i5 = i2;
                                    String str5 = str;
                                    if (str5 != null) {
                                        str3 = str5;
                                    }
                                    interfaceC1378100lrB.LIZIZ(jCurrentTimeMillis2, lValueOf2, "DOWNLOAD_TEMPLATE_ERROR", i5, str3);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }

                    @Override // X.C1112660ex3
                    public final void LIZLLL(ArrayList<MediaItem> arrayList6, ArrayList<TextItem> arrayList7) {
                        float fLJIIJ;
                        CutSameTemplateFragment cutSameTemplateFragment = this.LJ;
                        if (cutSameTemplateFragment.n && cutSameTemplateFragment.getView() != null) {
                            Context context = this.LJ.getContext();
                            if (context != null) {
                                CutSameTemplateFragment cutSameTemplateFragment2 = this.LJ;
                                long j = id;
                                long j2 = jCurrentTimeMillis;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath());
                                sb2.append("/cutsamezip/");
                                CutSource cutSource = cutSameTemplateFragment2.xV().a;
                                if (cutSource == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("cutSource");
                                    cutSource = null;
                                }
                                sb2.append(MD5Utils.getMD5String(cutSource.a));
                                sb2.append(".zip");
                                if (FileUtils.LIZJ(StringBuilderCache.release(sb2))) {
                                    fLJIIJ = FileUtils.LJIIJ(r5) / 1024.0f;
                                } else {
                                    fLJIIJ = 0.0f;
                                }
                                InterfaceC1377840lql interfaceC1377840lql3 = cutSameTemplateFragment2.BV().l;
                                if (interfaceC1377840lql3 != null) {
                                    interfaceC1377840lql3.LJIIJJI(Long.valueOf(j), fLJIIJ, 0, "", System.currentTimeMillis() - j2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        InterfaceC1378110lrC interfaceC1378110lrC6 = this.LJ.BV().c;
                        if (interfaceC1378110lrC6 != null) {
                            interfaceC1378110lrC6.e("getView == null, return");
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
                    @Override // X.C1112660ex3
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZJ(java.util.ArrayList<com.ss.android.ugc.cut_ui.MediaItem> r17, java.util.ArrayList<com.ss.android.ugc.cut_ui.TextItem> r18) {
                        /*
                            Method dump skipped, instructions count: 414
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: cn.everphoto.template_panel.fragment.CutSameTemplateFragment$downloadTemplate$listener$1.LIZJ(java.util.ArrayList, java.util.ArrayList):void");
                    }
                });
                Context context = getContext();
                if (context != null) {
                    C1112670ex4 c1112670ex4 = this.o;
                    Intrinsics.checkNotNull(c1112670ex4);
                    i = 1;
                    C765450Ttc.LIZ(context, zBooleanValue, cutSameInfo, c1112670ex4, null, false, BV().y);
                } else {
                    i = 1;
                }
                long id2 = epTemplateWrapper.getId();
                C1377930lqu c1377930lqu4 = this.f5117m;
                if (c1377930lqu4 != null && c1377930lqu4.LIZ(id2) != null && (c1377930lqu = this.f5117m) != null) {
                    if (((LinkedHashMap) c1377930lqu.LIZLLL).get(Long.valueOf(id2)) != null) {
                        return;
                    }
                }
                TemplateChangeDialog templateChangeDialogWV = wV();
                if (templateChangeDialogWV != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(templateChangeDialogWV);
                    templateChangeDialogWV.setProgress(0);
                    templateChangeDialogWV.setProgressWithAnimator(RangesKt___RangesKt.random(new IntRange(i, 20), Random.Default));
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Context context;
        int i;
        Window window;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onActivityCreated(bundle);
        C1377880lqp c1377880lqpZV = zV();
        if (c1377880lqpZV.b != null && c1377880lqpZV.a != null) {
            z = true;
        } else {
            z = false;
        }
        String string = null;
        if (!z) {
            try {
                FragmentManager fragmentManager = getFragmentManager();
                if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.remove(this);
                    fragmentTransactionBeginTransaction.commit();
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.z_a_res_0x7f0aab47);
        if (C1149770fuu.LIZ) {
            context = getContext();
            if (context != null) {
                i = R.string.__res_0x7f118abd;
                string = context.getString(i);
            }
        } else {
            context = getContext();
            if (context != null) {
                i = R.string.__res_0x7f118abe;
                string = context.getString(i);
            }
        }
        textView.setText(string);
        CutSameTemplateViewModel cutSameTemplateViewModelBV = BV();
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        cutSameTemplateViewModelBV.getClass();
        cutSameTemplateViewModelBV.a = resources;
        TemplateChangeDialog templateChangeDialogWV = wV();
        if (templateChangeDialogWV != null && (window = templateChangeDialogWV.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.windowAnimations = R.style.__res_0x7f120530;
        }
        if (zV().Zk1().LJFF) {
            ((ImageView) _$_findCachedViewById(R.id.op3)).setVisibility(0);
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.z_x);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        recyclerView.setLayoutManager(new ScrollToCenterLinearLayoutManager(contextRequireContext));
        C1378140lrF c1378140lrFAV = AV();
        c1378140lrFAV.getClass();
        c1378140lrFAV.e = this;
        if (zV().Zk1().LJI) {
            C1378140lrF c1378140lrFAV2 = AV();
            c1378140lrFAV2.getClass();
            c1378140lrFAV2.i = this;
        }
        if (C720670S8o.LIZ) {
            C1378140lrF c1378140lrFAV3 = AV();
            ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 2);
            c1378140lrFAV3.getClass();
            c1378140lrFAV3.f = aLambdaS913S0100000_29;
            c1378140lrFAV3.g = new ALambdaS913S0100000_29(this, 3);
            c1378140lrFAV3.h = new ALambdaS913S0100000_29(this, 4);
        }
        ((RecyclerView) _$_findCachedViewById(R.id.z_x)).setAdapter(AV());
        final InterfaceC1377840lql interfaceC1377840lql = BV().l;
        if (interfaceC1377840lql != null) {
            ((RecyclerView) _$_findCachedViewById(R.id.z_x)).addOnScrollListener(new RecyclerView.OnScrollListener(interfaceC1377840lql) { // from class: X.0lRb
                public final InterfaceC1377840lql a;

                {
                    Intrinsics.checkNotNullParameter(interfaceC1377840lql, "mobHelper");
                    this.a = interfaceC1377840lql;
                }

                public final void LLJJIJIL(RecyclerView recyclerView2) {
                    if (recyclerView2.getVisibility() == 0 && recyclerView2.getGlobalVisibleRect(new Rect())) {
                        try {
                            RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                            if (layoutManager != null) {
                                if (layoutManager instanceof LinearLayoutManager) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(Integer.valueOf(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition()));
                                    arrayList.add(Integer.valueOf(((LinearLayoutManager) layoutManager).findLastVisibleItemPosition()));
                                    if (!arrayList.isEmpty() && arrayList.size() >= 2) {
                                        int iIntValue = ((Number) arrayList.get(0)).intValue();
                                        Object obj = arrayList.get(1);
                                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                        int iIntValue2 = ((Number) obj).intValue();
                                        if (iIntValue <= iIntValue2) {
                                            while (true) {
                                                RecyclerView.Adapter adapter = recyclerView2.getAdapter();
                                                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type cn.everphoto.template_panel.helper.TemplateListAdapter");
                                                EpTemplateWrapper epTemplateWrapper = ((C1378140lrF) adapter).d.get(iIntValue);
                                                Intrinsics.checkNotNullExpressionValue(epTemplateWrapper, "get(...)");
                                                EpTemplateWrapper epTemplateWrapper2 = epTemplateWrapper;
                                                if (!epTemplateWrapper2.getHasReportEvent()) {
                                                    epTemplateWrapper2.setHasReportEvent(true);
                                                    this.a.LJIJ(iIntValue, Long.valueOf(epTemplateWrapper2.getId()), epTemplateWrapper2.getMeta());
                                                }
                                                if (iIntValue == iIntValue2) {
                                                    break;
                                                } else {
                                                    iIntValue++;
                                                }
                                            }
                                        }
                                    } else {
                                        return;
                                    }
                                }
                            } else {
                                layoutManager = null;
                            }
                            Result.m1866constructorimpl(layoutManager);
                        } catch (Throwable th) {
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrollStateChanged(recyclerView2, i2);
                    if (i2 != 0 && i2 != 1) {
                        return;
                    }
                    LLJJIJIL(recyclerView2);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView2, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrolled(recyclerView2, i2, i3);
                    LLJJIJIL(recyclerView2);
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.op3), new ACListenerS53S0100000_16(this, 0));
        if (zV().Zk1().LJIILL) {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(contextRequireContext2, 10.0f);
            _$_findCachedViewById(R.id.z_x).setPadding(iDip2Px, 0, iDip2Px, 0);
        }
        this.f5117m = new C1377930lqu();
        BV().x = this.f5117m;
        zV().v.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 18));
        zV().l.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 1));
        BV().A.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 2));
        BV().B.observe(getViewLifecycleOwner(), new AObjectS144S0100000_4(this, 1));
        BV().C.observe(getViewLifecycleOwner(), new AObjectS144S0100000_4(this, 2));
        BV().D.observe(getViewLifecycleOwner(), new AObjectS144S0100000_4(this, 3));
        BV().F.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 5));
        BV().N.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 6));
        xV().p.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 7));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.n = true;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0adc, viewGroup, false);
    }
}
