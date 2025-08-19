package X;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.i18n.NumberFormatWithSpace;
import com.ss.android.ugc.aweme.property.AICreationAddEnable;
import com.ss.android.ugc.aweme.property.AICreationGifCover;
import com.ss.android.ugc.aweme.rv.IPanel;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AICategory;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.AITemplateAdapter$mHandler$2;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0GcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423560GcR extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements C0GWL {
    public final AICategory a;
    public final InterfaceC420160GSt b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final String h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1572m;
    public int n;
    public int o;
    public final SimpleDateFormat p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1573t;
    public Function0<Unit> u;
    public Function1<? super LoadType, Unit> v;
    public Function1<? super LoadType, Unit> w;
    public final View x;
    public final SimpleDateFormat y;

    public final List<AbstractC423750Gck> LLLLL() {
        return (List) this.l.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if ((this.a instanceof AICategory.My) && AICreationAddEnable.LIZ()) {
            return LLLLL().size() + 2;
        }
        int size = LLLLL().size();
        return size + 1;
    }

    public final C423680Gcd LLLLLIL(int i) {
        if (i >= 0 && i < LLLLL().size()) {
            AbstractC423750Gck abstractC423750Gck = (AbstractC423750Gck) CollectionsKt___CollectionsKt.getOrNull(LLLLL(), i);
            if (abstractC423750Gck instanceof C423680Gcd) {
                return (C423680Gcd) abstractC423750Gck;
            }
            return null;
        }
        return null;
    }

    public final void LLLLLJLJLL(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = this.n;
            marginLayoutParams.height = this.o;
            marginLayoutParams2 = marginLayoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
    }

    public final void LLLLLL(SmartImageView coverView) {
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        if (AICreationGifCover.LIZ()) {
            coverView.setUserVisibleHint(true);
            coverView.startAnimation();
        }
    }

    public final String LLLLJI(long j) {
        String displayCount2 = NumberFormatWithSpace.getDisplayCount2(j);
        Intrinsics.checkNotNull(displayCount2);
        if (Character.isDigit(StringsKt___StringsKt.last(displayCount2))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(NumberFormatWithSpace.getDisplayCount2(j));
            sb.append(" 人");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(NumberFormatWithSpace.getDisplayCount2(j));
        sb2.append((char) 20154);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof InterfaceC423780Gcn) && AICreationGifCover.LIZ()) {
            InterfaceC423780Gcn interfaceC423780Gcn = (InterfaceC423780Gcn) holder;
            interfaceC423780Gcn.getCoverView().setAttached(true);
            LLLLLL(interfaceC423780Gcn.getCoverView());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof InterfaceC423780Gcn) && AICreationGifCover.LIZ()) {
            InterfaceC423780Gcn interfaceC423780Gcn = (InterfaceC423780Gcn) holder;
            interfaceC423780Gcn.getCoverView().setAttached(false);
            SmartImageView coverView = interfaceC423780Gcn.getCoverView();
            Intrinsics.checkNotNullParameter(coverView, "coverView");
            if (AICreationGifCover.LIZ()) {
                coverView.setUserVisibleHint(false);
                coverView.stopAnimation();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        AbstractC423750Gck abstractC423750Gck = (AbstractC423750Gck) CollectionsKt___CollectionsKt.getOrNull(LLLLL(), i);
        if (abstractC423750Gck instanceof C423770Gcm) {
            return 4;
        }
        if (this.a instanceof AICategory.My) {
            if (AICreationAddEnable.LIZ()) {
                if (i != LLLLL().size() + 1) {
                    if (i == LLLLL().size()) {
                        return 2;
                    }
                    return 5;
                }
                return 6;
            }
            if (i == LLLLL().size()) {
                return 6;
            }
            return 5;
        }
        if (i == LLLLL().size()) {
            return 1;
        }
        if (i == 0 && (LLLLL().get(0) instanceof C423670Gcc)) {
            return 9;
        }
        if (abstractC423750Gck != null && C423690Gce.LIZ(abstractC423750Gck)) {
            return 3;
        }
        return 0;
    }

    @Override // X.C0GWL
    public final void LLLLIILLL(AiProfileModelResponse portraitResponse) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(portraitResponse, "portraitResponse");
        if (!((Boolean) this.j.getValue()).booleanValue()) {
            return;
        }
        List<AbstractC423750Gck> listLLLLL = LLLLL();
        AbstractC423750Gck abstractC423750Gck = null;
        if ((listLLLLL instanceof CopyOnWriteArrayList) && (copyOnWriteArrayList = (CopyOnWriteArrayList) listLLLLL) != null) {
            if (!copyOnWriteArrayList.isEmpty()) {
                AbstractC423750Gck abstractC423750Gck2 = LLLLL().get(0);
                if ((abstractC423750Gck2 instanceof C423670Gcc) && abstractC423750Gck2 != null) {
                    if (!copyOnWriteArrayList.isEmpty()) {
                        AbstractC423750Gck abstractC423750Gck3 = LLLLL().get(0);
                        if ((abstractC423750Gck3 instanceof C423670Gcc) && abstractC423750Gck3 != null) {
                            AbstractC423750Gck abstractC423750Gck4 = LLLLL().get(0);
                            if (abstractC423750Gck4 instanceof C423670Gcc) {
                                abstractC423750Gck = abstractC423750Gck4;
                            }
                            if (!portraitResponse.equals(abstractC423750Gck)) {
                                copyOnWriteArrayList.remove(0);
                                copyOnWriteArrayList.add(0, new C423670Gcc(portraitResponse.copy(portraitResponse.statusCode, portraitResponse.statusMsg, portraitResponse.model, portraitResponse.remainingTimes)));
                                ((Handler) this.i.getValue()).post(new Runnable() { // from class: X.0Gcj
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.a.notifyDataSetChanged();
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            copyOnWriteArrayList.add(0, new C423670Gcc(portraitResponse.copy(portraitResponse.statusCode, portraitResponse.statusMsg, portraitResponse.model, portraitResponse.remainingTimes)));
            ((Handler) this.i.getValue()).post(new Runnable() { // from class: X.0Gci
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.notifyDataSetChanged();
                }
            });
        }
    }

    public static void LLLLIL(List list, AbstractC423750Gck item) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        if (list instanceof ArrayList) {
            ((ArrayList) list).add(item);
        } else {
            if (!(list instanceof CopyOnWriteArrayList)) {
                return;
            }
            ((CopyOnWriteArrayList) list).add(item);
        }
    }

    public final void LLLLLILLIL(int i, Effect effect) {
        if (C13384055n.LIZ(this.x)) {
            return;
        }
        String str = this.f;
        String str2 = this.d;
        String str3 = this.h;
        String mobName = this.a.getMobName();
        long used_count = effect.getUsed_count();
        int i2 = i + 1;
        String effectId = effect.getEffectId();
        String effect_source_id = effect.getEffect_source_id();
        if (effect_source_id == null) {
            effect_source_id = effect.getEffectId();
        }
        AIGCMobUtils.LJJIJLIJ(str, str2, str3, mobName, used_count, i2, effectId, effect_source_id, C418540GMn.LJIIJ(effect), null, null, C418540GMn.LJIJJLI(effect));
        this.b.LLLIIIIL(effect, this.a.getMobName());
    }

    public final void LLLLLJIL(int i, Effect effect) {
        if (C13384055n.LIZ(this.x)) {
            return;
        }
        String str = this.f;
        String str2 = this.d;
        String str3 = this.h;
        String mobName = this.a.getMobName();
        long used_count = effect.getUsed_count();
        int i2 = i + 1;
        String effectId = effect.getEffectId();
        String effect_source_id = effect.getEffect_source_id();
        if (effect_source_id == null) {
            effect_source_id = effect.getEffectId();
        }
        AIGCMobUtils.LJJIJLIJ(str, str2, str3, mobName, used_count, i2, effectId, effect_source_id, C418540GMn.LJIIJ(effect), null, null, C418540GMn.LJIJJLI(effect));
        this.b.LJJJJLI(effect, effect.getEffectId(), CollectionsKt__CollectionsKt.emptyList(), null, "aicreation_record_enter_from_tab", this.a.getMobName(), null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i) {
            case 1:
            case 6:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0201, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C423650Gca(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            case 2:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0204, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C423720Gch(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            case 3:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0203, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                return new C423710Gcg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            case 4:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0208, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4) { // from class: X.0Gcl
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "itemView");
                    }
                };
            case 5:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0205, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                return new C423610GcW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
            case 7:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0207, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                return new C423600GcV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
            case 8:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0206, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
                return new C423660Gcb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
            case 9:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d020b, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, "inflate(...)");
                return new C423700Gcf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
            default:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0202, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9);
                return new C423590GcU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9);
        }
    }

    @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
    public final void onFetchSuccess(LoadType type, IPanel iPanel) {
        AbstractC423750Gck abstractC423750Gck;
        C0GWP data = (C0GWP) iPanel;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        int i = C423450GcG.LIZ[type.ordinal()];
        int size = 0;
        if (i != 1) {
            if (i == 2) {
                int size2 = LLLLL().size();
                List<Effect> list = data.LIZ;
                if (list != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C423680Gcd((Effect) it.next()));
                    }
                    List<AbstractC423750Gck> listLLLLL = LLLLL();
                    if (listLLLLL instanceof ArrayList) {
                        ((ArrayList) listLLLLL).addAll(arrayList);
                    } else if (listLLLLL instanceof CopyOnWriteArrayList) {
                        ((CopyOnWriteArrayList) listLLLLL).addAll(arrayList);
                    }
                }
                this.r = data.LIZIZ;
                this.s = false;
                List<Effect> list2 = data.LIZ;
                if (list2 != null) {
                    size = list2.size();
                }
                notifyItemRangeChanged(size2, size);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if ((!LLLLL().isEmpty()) && (LLLLL().get(0) instanceof C423670Gcc)) {
                abstractC423750Gck = LLLLL().get(0);
            } else {
                abstractC423750Gck = null;
            }
            List<AbstractC423750Gck> listLLLLL2 = LLLLL();
            if (listLLLLL2 instanceof ArrayList) {
                ((ArrayList) listLLLLL2).clear();
            } else if (listLLLLL2 instanceof CopyOnWriteArrayList) {
                ((CopyOnWriteArrayList) listLLLLL2).clear();
            }
            AbstractC423750Gck abstractC423750Gck2 = abstractC423750Gck;
            if (abstractC423750Gck2 != null) {
                LLLLIL(LLLLL(), abstractC423750Gck2);
            }
            List<Effect> list3 = data.LIZ;
            if (list3 != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new C423680Gcd((Effect) it2.next()));
                }
                List<AbstractC423750Gck> listLLLLL3 = LLLLL();
                if (listLLLLL3 instanceof ArrayList) {
                    ((ArrayList) listLLLLL3).addAll(arrayList2);
                } else if (listLLLLL3 instanceof CopyOnWriteArrayList) {
                    ((CopyOnWriteArrayList) listLLLLL3).addAll(arrayList2);
                }
            }
            this.r = data.LIZIZ;
            this.q = false;
            notifyDataSetChanged();
        }
        Function1<? super LoadType, Unit> function1 = this.w;
        if (function1 != null) {
            function1.invoke(type);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x06bc  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(final androidx.recyclerview.widget.RecyclerView.ViewHolder r28, int r29) {
        /*
            Method dump skipped, instructions count: 1864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C423560GcR.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
    public final void onFetchFailed(LoadType type, int i, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Function1<? super LoadType, Unit> function1 = this.v;
        if (function1 != null) {
            function1.invoke(type);
        }
        if (type == LoadType.MORE) {
            this.s = false;
            this.f1573t = true;
            if (this.a instanceof AICategory.My) {
                if (AICreationAddEnable.LIZ()) {
                    notifyItemChanged(LLLLL().size() + 1);
                    return;
                } else {
                    notifyItemChanged(LLLLL().size());
                    return;
                }
            }
            notifyItemChanged(LLLLL().size());
        }
    }

    public C423560GcR(Context context, AICategory category, InterfaceC420160GSt aiCreationActionListener, String str, String str2, String str3, Integer num, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(aiCreationActionListener, "aiCreationActionListener");
        this.a = category;
        this.b = aiCreationActionListener;
        this.c = 12;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = num;
        this.h = str4;
        this.i = LazyKt__LazyJVMKt.lazy((AITemplateAdapter$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AITemplateAdapter$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AITemplateAdapter$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(836));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(837));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 529));
        this.f1572m = true;
        this.p = new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault());
        this.q = true;
        this.x = new View(context);
        int iLJIIIZ = (C706770RhA.LJIIIZ(context) - ((int) C04AB.LIZ(context, 8.0f))) / 2;
        this.n = iLJIIIZ;
        this.o = (int) (((iLJIIIZ / 3.0f) * 4.0f) + C04AB.LIZ(context, 44.0f));
        this.y = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
    }
}
