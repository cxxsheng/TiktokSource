package com.bytedance.android.format.live.rips.interaction.edit.musicpanel;

import X.C2277511DyU;
import X.C2277641Dyh;
import X.C2277931DzA;
import X.C836260WkX;
import X.InterfaceC1162704Zy;
import X.InterfaceC827340WQv;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveMusicChooseDialog extends LiveDialogFragment {
    public static final C2277511DyU Companion = new Object() { // from class: X.1DyU
    };
    public C836260WkX adapter;
    public final CompositeDisposable cd = new CompositeDisposable();
    public View closeBtn;
    public Float curVolume;
    public View generateBtn;
    public boolean isGenerating;
    public InterfaceC827340WQv musicItemListener;
    public RecyclerView recyclerView;
    public List<SingleSong> songList;

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.cd.clear();
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        Context context = getContext();
        if (context != null) {
            return (FormatLiveServiceLogic) RipsDslKt.getRipsService(context, FormatLiveServiceLogic.class, RipsScene.FamiliarList);
        }
        return null;
    }

    private final void initData() {
        List<SingleSong> list = this.songList;
        if (list != null && !list.isEmpty()) {
            refreshAdapter();
        } else {
            getSongList();
        }
    }

    private final void initViews() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        C836260WkX c836260WkX = new C836260WkX();
        this.adapter = c836260WkX;
        c836260WkX.d = this.curVolume;
        c836260WkX.c = this.musicItemListener;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c836260WkX);
        }
    }

    private final void initWindow() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.gravity = 80;
                attributes.height = -2;
            }
            if (window != null) {
                window.setAttributes(attributes);
                window.setDimAmount(0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c A[PHI: r4
      0x001c: PHI (r4v6 java.lang.String) = (r4v0 java.lang.String), (r4v8 java.lang.String) binds: [B:11:0x001a, B:9:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086 A[PHI: r4
      0x0086: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String), (r4v6 java.lang.String) binds: [B:11:0x001a, B:13:0x001e, B:15:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a A[PHI: r3 r4
      0x008a: PHI (r3v1 int) = (r3v0 int), (r3v4 int), (r3v4 int), (r3v4 int), (r3v4 int) binds: [B:29:0x0087, B:18:0x0032, B:20:0x0038, B:22:0x0040, B:24:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x008a: PHI (r4v2 java.lang.String) = 
      (r4v1 java.lang.String)
      (r4v5 java.lang.String)
      (r4v5 java.lang.String)
      (r4v5 java.lang.String)
      (r4v5 java.lang.String)
     binds: [B:29:0x0087, B:18:0x0032, B:20:0x0038, B:22:0x0040, B:24:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getSongList() {
        /*
            r5 = this;
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic r1 = r5.getLiveServiceLogic()
            if (r1 == 0) goto L18
            X.1DzA r0 = r1.c
            if (r0 == 0) goto L18
            X.06eo r0 = r0.zl1()
            if (r0 == 0) goto L18
            java.lang.Object r4 = r0.getValue()
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L1c
        L18:
            java.lang.String r4 = ""
            if (r1 == 0) goto L86
        L1c:
            X.1DzA r0 = r1.c
            if (r0 == 0) goto L86
            X.04Zt r0 = r0.Kl1()
            if (r0 == 0) goto L86
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
        L30:
            X.1DzA r0 = r1.c
            if (r0 == 0) goto L8a
            X.04Zy r0 = r0.pl1()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.format.model.FormatLiveRoom r0 = (com.bytedance.android.format.model.FormatLiveRoom) r0
            if (r0 == 0) goto L8a
            com.bytedance.android.format.model.FormatLiveRoom$AvatarInfo r0 = r0.getAvatarInfo()
            if (r0 == 0) goto L8a
            long r1 = r0.getAvatarUid()
        L4c:
            java.lang.String r0 = "请求"
            com.bytedance.android.format.utils.FormatUtil.LJIIZILJ(r0)
            io.reactivex.Observable r1 = X.C2277901Dz7.LIZLLL(r3, r1, r4)
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r4 = r1.compose(r0)
            kotlin.jvm.internal.ALambdaS933S0100000_49 r1 = new kotlin.jvm.internal.ALambdaS933S0100000_49
            r0 = 46
            r1.<init>(r5, r0)
            Y.AConsumerS136S0100000_49 r3 = new Y.AConsumerS136S0100000_49
            r0 = 21
            r3.<init>(r1, r0)
            r0 = 1
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r2 = kotlin.jvm.internal.AFLambdaS378S0000000_20.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r2 = (kotlin.jvm.internal.AFLambdaS378S0000000_20) r2
            Y.AConsumerS136S0100000_49 r1 = new Y.AConsumerS136S0100000_49
            r0 = 21
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            io.reactivex.disposables.CompositeDisposable r0 = r5.cd
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
            return
        L86:
            r3 = 0
            if (r1 == 0) goto L8a
            goto L30
        L8a:
            r1 = 0
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicChooseDialog.getSongList():void");
    }

    public final void refreshAdapter() {
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyGl1;
        C2277641Dyh value;
        Long lValueOf;
        List<SingleSong> list = this.songList;
        if (list != null) {
            FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic(getContext());
            if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162704ZyGl1 = c2277931DzA.gl1()) != null && (value = interfaceC1162704ZyGl1.getValue()) != null && (lValueOf = Long.valueOf(value.LIZJ())) != null && lValueOf.longValue() > 0) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        break;
                    }
                    if (Intrinsics.areEqual(lValueOf, list.get(i).getSongId())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setSelectedDataPosition:");
                        sb.append(lValueOf);
                        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
                        C836260WkX c836260WkX = this.adapter;
                        if (c836260WkX != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("setSelectedDataPosition:");
                            sb2.append(i);
                            ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb2));
                            c836260WkX.b = i;
                        }
                    } else {
                        i++;
                    }
                }
            }
            C836260WkX c836260WkX2 = this.adapter;
            if (c836260WkX2 != null) {
                ((ArrayList) c836260WkX2.a).clear();
                ((ArrayList) c836260WkX2.a).addAll(list);
                c836260WkX2.notifyDataSetChanged();
            }
        }
    }

    public final void setCurSongList(List<SingleSong> list) {
        this.songList = list;
    }

    public final void setMusicItemListener(InterfaceC827340WQv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.musicItemListener = listener;
    }

    private final FormatLiveServiceLogic getLiveServiceLogic(Context context) {
        if (context != null) {
            return (FormatLiveServiceLogic) RipsDslKt.getRipsService(context, FormatLiveServiceLogic.class, RipsScene.FamiliarList);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120bd7);
    }

    public final void setCurVolume(Float f) {
        this.curVolume = f;
        C836260WkX c836260WkX = this.adapter;
        if (c836260WkX != null) {
            c836260WkX.d = f;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initWindow();
        initViews();
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d123f, viewGroup, false);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vp6);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
