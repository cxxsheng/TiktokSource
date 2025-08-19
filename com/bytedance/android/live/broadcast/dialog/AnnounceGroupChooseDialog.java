package com.bytedance.android.live.broadcast.dialog;

import X.C1627510sLS;
import X.C183P;
import X.C188Z;
import X.C212765188a;
import X.C212766188b;
import X.C212768188d;
import X.C289810BHk;
import X.InterfaceC1616790s4A;
import Y.ACListenerS29S0200000_16;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import Y.AConsumerS130S0100000_43;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.broadcast.viewmodel.GroupChooseVM;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnounceGroupChooseDialog extends AnnounceBottomDialogFragment {
    public static final C212766188b Companion = new Object() { // from class: X.188b
    };
    public C188Z adapter;
    public C289810BHk announceInfoItem;
    public ImageView backIv;
    public RecyclerView.LayoutManager layoutManager;
    public RecyclerView recyclerView;
    public Button shareBtn;
    public GroupChooseVM vm;
    public Disposable vmDisposable;
    public List<C212768188d> convertGroupInfos = new ArrayList();
    public final CompositeDisposable cd = new CompositeDisposable();

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.vmDisposable;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.cd.dispose();
    }

    private final void createViewModel() {
        if (this.announceInfoItem == null || getContext() == null) {
            return;
        }
        Pair pairLIZ = C183P.LIZ(new ALambdaS874S0100000_43(this, 22));
        this.vm = (GroupChooseVM) pairLIZ.getFirst();
        Disposable disposable = this.vmDisposable;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.vmDisposable = (Disposable) pairLIZ.getSecond();
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        AnnounceChooseViewModel.f5657J.getClass();
        C183P.LIZLLL(AnnounceChooseViewModel.L, c1627510sLS);
    }

    private final void observeViewModel() {
        GroupChooseVM groupChooseVM = this.vm;
        if (groupChooseVM != null) {
            RxUtilKt.LIZIZ(groupChooseVM.getState().onValueChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 58), 81)), this.cd);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) groupChooseVM.h.LIZ(groupChooseVM, GroupChooseVM.i[1])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 59), 81)), this.cd);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBottomDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.requestFeature(1);
        }
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.188Z, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Object next;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.backIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mmj);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_i);
        this.shareBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.blb);
        ImageView imageView = this.backIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 186));
        }
        Button button = this.shareBtn;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS53S0100000_16(this, 8));
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.layoutManager = linearLayoutManager;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        try {
            HashSet<String> hashSetLIZ = LivePluginProperties.LJIL.LIZ();
            Intrinsics.checkNotNullExpressionValue(hashSetLIZ, "getValue(...)");
            HashSet<String> hashSet = hashSetLIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
            for (String str : hashSet) {
                Intrinsics.checkNotNull(str);
                arrayList.add(Long.valueOf(Long.parseLong(str)));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                Iterator<T> it2 = this.convertGroupInfos.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((C212768188d) next).LIZJ == jLongValue) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C212768188d c212768188d = (C212768188d) next;
                if (c212768188d == null) {
                    LivePluginProperties.LJIL.LIZ().remove(String.valueOf(jLongValue));
                } else {
                    c212768188d.LIZIZ = true;
                }
            }
            createViewModel();
            observeViewModel();
            ?? r2 = new RecyclerView.Adapter<C212765188a>(this.convertGroupInfos, this.vm) { // from class: X.188Z
                public final List<C212768188d> a;
                public final GroupChooseVM b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(dataList, "dataList");
                    this.a = dataList;
                    this.b = groupChooseVM;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d37bf, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C212765188a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    C212765188a holder = (C212765188a) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C212768188d data = this.a.get(i);
                    holder.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (IsNotNullOrEmptyKt.isNotNullOrEmpty(data.LIZLLL)) {
                        HSImageView hSImageView = holder.c;
                        ImageModel imageModelGenBy = ImageModel.genBy(data.LIZLLL);
                        int i2 = holder.f;
                        LiveImageUtils.LJIIL(hSImageView, imageModelGenBy, i2, i2);
                    }
                    TextView textView = holder.d;
                    if (textView != null) {
                        textView.setText(data.LIZ);
                    }
                    if (data.LIZIZ) {
                        ImageView imageView2 = holder.e;
                        if (imageView2 != null) {
                            imageView2.setImageResource(R.drawable.__res_0x7f085fb3);
                        }
                    } else {
                        ImageView imageView3 = holder.e;
                        if (imageView3 != null) {
                            imageView3.setImageResource(R.drawable.__res_0x7f085fb5);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS29S0200000_16(data, holder, 17));
                }
            };
            this.adapter = r2;
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 != 0) {
                recyclerView2.setAdapter(r2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.AnnounceGroupChooseDialog", "ovcr", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create AnnounceGroupChooseDialog error: ");
            sb.append(e.getMessage());
            ALogger.e("AnnounceGroupChooseDialog", StringBuilderCache.release(sb));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d37be, viewGroup, false);
    }
}
