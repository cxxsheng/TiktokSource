package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.arch.core.util.Function;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.decoration.SetupPreviewStickerFragment;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07aQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1929907aQ extends Fragment implements SceneInterface {
    public static final /* synthetic */ int h = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public C1480460oWH d;
    public C1930007aR e;
    public C1930007aR f;
    public DataCenter g;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/decoration/StickerPageFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StickerPageFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final boolean uV() {
        Bundle arguments = getArguments();
        if (arguments == null || arguments.getInt("extra.page_type") != 0) {
            return false;
        }
        return true;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0oWZ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0oWZ] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List<com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration>] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List<RoomDecoration> listEmptyList;
        ?? LJI;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        int i = arguments.getInt("extra.page_type");
        boolean zUV = uV();
        this.e = new C1930007aR(i, new Function() { // from class: X.0oWZ
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                RoomDecoration roomDecoration = (RoomDecoration) obj;
                if (roomDecoration.isComposeSticker()) {
                    FragmentTransaction fragmentTransactionBeginTransaction = this.LIZ.getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.ttlive_slide_in_right, R.anim.ttlive_slide_out_right);
                    C1929907aQ c1929907aQ = this.LIZ;
                    Intrinsics.checkNotNull(roomDecoration);
                    C1480460oWH c1480460oWH = c1929907aQ.d;
                    if (c1480460oWH != null) {
                        c1480460oWH.LJIIIZ();
                    }
                    DataCenter dataCenter = c1929907aQ.g;
                    SetupPreviewStickerFragment setupPreviewStickerFragment = new SetupPreviewStickerFragment();
                    setupPreviewStickerFragment.d = roomDecoration;
                    setupPreviewStickerFragment.g = dataCenter;
                    List<C0AGC> listEmptyList2 = roomDecoration.textComposeOptions;
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    setupPreviewStickerFragment.e = listEmptyList2;
                    if (setupPreviewStickerFragment.getArguments() == null) {
                        setupPreviewStickerFragment.setArguments(new Bundle());
                    }
                    Bundle arguments2 = setupPreviewStickerFragment.getArguments();
                    if (arguments2 != null) {
                        arguments2.putAll(c1929907aQ.getArguments());
                    }
                    fragmentTransactionBeginTransaction.add(R.id.eyn, setupPreviewStickerFragment);
                    fragmentTransactionBeginTransaction.addToBackStack(null);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    return null;
                }
                RxBus.LIZJ().LIZ(new C0BK1(roomDecoration));
                return null;
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.r_7_res_0x7f0a78cd)).setAdapter(this.e);
        if (zUV) {
            this.f = new C1930007aR(i, new Function() { // from class: X.0oWZ
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    RoomDecoration roomDecoration = (RoomDecoration) obj;
                    if (roomDecoration.isComposeSticker()) {
                        FragmentTransaction fragmentTransactionBeginTransaction = this.LIZ.getChildFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.ttlive_slide_in_right, R.anim.ttlive_slide_out_right);
                        C1929907aQ c1929907aQ = this.LIZ;
                        Intrinsics.checkNotNull(roomDecoration);
                        C1480460oWH c1480460oWH = c1929907aQ.d;
                        if (c1480460oWH != null) {
                            c1480460oWH.LJIIIZ();
                        }
                        DataCenter dataCenter = c1929907aQ.g;
                        SetupPreviewStickerFragment setupPreviewStickerFragment = new SetupPreviewStickerFragment();
                        setupPreviewStickerFragment.d = roomDecoration;
                        setupPreviewStickerFragment.g = dataCenter;
                        List<C0AGC> listEmptyList2 = roomDecoration.textComposeOptions;
                        if (listEmptyList2 == null) {
                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        setupPreviewStickerFragment.e = listEmptyList2;
                        if (setupPreviewStickerFragment.getArguments() == null) {
                            setupPreviewStickerFragment.setArguments(new Bundle());
                        }
                        Bundle arguments2 = setupPreviewStickerFragment.getArguments();
                        if (arguments2 != null) {
                            arguments2.putAll(c1929907aQ.getArguments());
                        }
                        fragmentTransactionBeginTransaction.add(R.id.eyn, setupPreviewStickerFragment);
                        fragmentTransactionBeginTransaction.addToBackStack(null);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        return null;
                    }
                    RxBus.LIZJ().LIZ(new C0BK1(roomDecoration));
                    return null;
                }
            });
            ((RecyclerView) _$_findCachedViewById(R.id.yrh)).setAdapter(this.f);
        }
        C1480460oWH c1480460oWH = this.d;
        if (c1480460oWH == null) {
            return;
        }
        if (!uV() || (listEmptyList = c1480460oWH.LJIIIIZZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = !listEmptyList.isEmpty();
        UtilityKotlinExtentionsKt.LJJIFFI(_$_findCachedViewById(R.id.r_8_res_0x7f0a78ce), zUV);
        UtilityKotlinExtentionsKt.LJJIFFI(_$_findCachedViewById(R.id.yri), z);
        UtilityKotlinExtentionsKt.LJJIFFI(_$_findCachedViewById(R.id.yrh), z);
        C1930007aR c1930007aR = this.e;
        if (c1930007aR != null) {
            if (uV()) {
                List<RoomDecoration> listLIZIZ = c1480460oWH.LIZIZ();
                if (listLIZIZ != null) {
                    LJI = new ArrayList();
                    for (Object obj : listLIZIZ) {
                        if (((RoomDecoration) obj).isComposeSticker()) {
                            LJI.add(obj);
                        }
                    }
                } else {
                    LJI = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                LJI = c1480460oWH.LJI();
                if (LJI == 0) {
                    LJI = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            c1930007aR.a = LJI;
            c1930007aR.notifyDataSetChanged();
        }
        C1930007aR c1930007aR2 = this.f;
        if (c1930007aR2 != null) {
            c1930007aR2.a = listEmptyList;
            c1930007aR2.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bef, viewGroup, false);
    }
}
