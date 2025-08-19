package X;

import Y.ACListenerS15S0101000_24;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.visualsearch.ui.SearchGridView;
import com.ss.android.ugc.aweme.search.visualsearch.vm.HistoryState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchHistoryViewModel;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ctV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033580ctV extends BaseAdapter {
    public final List<ScanHistory> a;
    public final SearchGridView b;
    public int c;
    public boolean d;
    public VisualSearchHistoryViewModel e;
    public SearchEnterParam f;
    public String g;
    public int h;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.a.get(i);
    }

    public C1033580ctV(List<ScanHistory> data, SearchGridView searchGridView) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(searchGridView, "searchGridView");
        this.a = data;
        this.b = searchGridView;
        this.c = -1;
        this.g = "";
        this.h = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [T, X.0ctU, java.lang.Object] */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        Object tag;
        RemoteImageView remoteImageView;
        RemoteImageView remoteImageView2;
        FragmentActivity fragmentActivity;
        NextLiveData<HistoryState> nextLiveDataZk1;
        ImageView imageView;
        ImageView imageView2;
        NextLiveData<HistoryState> nextLiveDataZk12;
        ImageView imageView3;
        RemoteImageView remoteImageView3;
        Context context;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        HistoryState value = null;
        if (view == null) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            } else {
                context = null;
            }
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d30cd, (ViewGroup) null);
            RemoteImageView remoteImageView4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.history_card_item_image);
            ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.history_card_delete_btn);
            Intrinsics.checkNotNull(remoteImageView4);
            Intrinsics.checkNotNull(imageView4);
            ?? c1033570ctU = new C1033570ctU(remoteImageView4, imageView4);
            objectRef.element = c1033570ctU;
            viewInflate.setTag(c1033570ctU);
            view2 = viewInflate;
        } else {
            Object tag2 = view.getTag();
            boolean z = tag2 instanceof C1033570ctU;
            T t2 = tag2;
            if (!z) {
                t2 = 0;
            }
            objectRef.element = t2;
            view2 = view;
        }
        if (Intrinsics.areEqual(this.a.get(i).getId(), "blank")) {
            view2.setVisibility(4);
            return view2;
        }
        C1033570ctU c1033570ctU2 = (C1033570ctU) objectRef.element;
        if (c1033570ctU2 != null && (remoteImageView3 = c1033570ctU2.LIZ) != null) {
            tag = remoteImageView3.getTag();
        } else {
            tag = null;
        }
        String srcImage = this.a.get(i).getSrcImage();
        if (tag == null || ((String) tag).length() <= 0 || !Intrinsics.areEqual(srcImage, tag)) {
            C1033570ctU c1033570ctU3 = (C1033570ctU) objectRef.element;
            if (c1033570ctU3 != null && (remoteImageView2 = c1033570ctU3.LIZ) != null) {
                remoteImageView2.setImageURI(Uri.fromFile(new File(this.a.get(i).getSrcImage())));
            }
            C1033570ctU c1033570ctU4 = (C1033570ctU) objectRef.element;
            if (c1033570ctU4 != null && (remoteImageView = c1033570ctU4.LIZ) != null) {
                remoteImageView.setTag(srcImage);
            }
        }
        C1033570ctU c1033570ctU5 = (C1033570ctU) objectRef.element;
        if (c1033570ctU5 != null && (imageView3 = c1033570ctU5.LIZIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS15S0101000_24(this, i, 3));
        }
        Context context2 = view2.getContext();
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            this.f = C1168140gOX.LJIJJLI(fragmentActivity);
            if (C1035560cwh.LIZ(fragmentActivity) != null) {
                VisualSearchHistoryViewModel visualSearchHistoryViewModelLIZ = C1035560cwh.LIZ(fragmentActivity);
                this.e = visualSearchHistoryViewModelLIZ;
                if (visualSearchHistoryViewModelLIZ != null && (nextLiveDataZk12 = visualSearchHistoryViewModelLIZ.Zk1()) != null) {
                    value = nextLiveDataZk12.getValue();
                }
                if (value == HistoryState.DELETE) {
                    C1033570ctU c1033570ctU6 = (C1033570ctU) objectRef.element;
                    if (c1033570ctU6 != null && (imageView2 = c1033570ctU6.LIZIZ) != null) {
                        imageView2.setVisibility(0);
                    }
                } else {
                    C1033570ctU c1033570ctU7 = (C1033570ctU) objectRef.element;
                    if (c1033570ctU7 != null && (imageView = c1033570ctU7.LIZIZ) != null) {
                        imageView.setVisibility(8);
                    }
                }
            }
            VisualSearchHistoryViewModel visualSearchHistoryViewModelLIZ2 = C1035560cwh.LIZ(fragmentActivity);
            if (visualSearchHistoryViewModelLIZ2 != null && (nextLiveDataZk1 = visualSearchHistoryViewModelLIZ2.Zk1()) != null) {
                nextLiveDataZk1.observe(fragmentActivity, new AObjectS162S0100000_24(objectRef, 130));
            }
        }
        if (this.c == i) {
            view2.setVisibility(4);
            return view2;
        }
        view2.setVisibility(0);
        return view2;
    }
}
