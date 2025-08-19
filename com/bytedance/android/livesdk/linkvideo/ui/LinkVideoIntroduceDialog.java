package com.bytedance.android.livesdk.linkvideo.ui;

import X.C01XV;
import X.C01XX;
import X.C1423605ax;
import X.C1621630sBy;
import X.C287770B9o;
import X.C287780B9p;
import Y.ACListenerS43S0100000_6;
import Y.ASListenerS2S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class LinkVideoIntroduceDialog extends LiveDialogFragment {
    public static String extra;
    public boolean isSlidBottom;
    public C287780B9p mAdapter;
    public String mAnchorId = "";
    public ImageView mBackIv;
    public Button mLinkVideoBtn;
    public ViewGroup mLinkVideoVg;
    public RecyclerView mListRv;
    public View mNavLine;
    public static final C287770B9o Companion = new Object() { // from class: X.0B9o
    };
    public static boolean isShowOptLayout = true;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        extra = null;
        isShowOptLayout = true;
    }

    private final void setGravityBottom() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.gravity = 80;
                attributes.width = -1;
            }
            if (window != null) {
                window.setAttributes(attributes);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        super.onResume();
        int iLIZJ = C1621630sBy.LIZJ(484.0f);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, iLIZJ);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.0B9p] */
    private final void initAdapter() {
        Object objCreateFailure;
        try {
            List list = (List) GsonHelper.get().fromJson(extra, new TypeToken<List<? extends C01XV>>() { // from class: X.089M
            }.getType());
            final ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNull(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<C01XX> listLIZ = ((C01XV) it.next()).LIZ();
                if (listLIZ != null) {
                    arrayList.addAll(listLIZ);
                }
            }
            final Context context = getContext();
            this.mAdapter = new RecyclerView.Adapter<RecyclerView.ViewHolder>(context, arrayList) { // from class: X.0B9p
                public final Context a;
                public final List<C01XX> b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemViewType(int i) {
                    return this.b.get(i).LIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(arrayList, "list");
                    this.a = context;
                    this.b = new ArrayList();
                    this.b = arrayList;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (i != 0) {
                        if (i != 1) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3eff, parent, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return new C287800B9r(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3f00, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        return new C287790B9q(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3eff, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    return new C287800B9r(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C01XX data = this.b.get(i);
                    if (holder instanceof C287800B9r) {
                        C287800B9r c287800B9r = (C287800B9r) holder;
                        c287800B9r.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        TextView textView = c287800B9r.a;
                        if (textView != null) {
                            textView.setText(data.LIZIZ);
                        }
                        TextView textView2 = c287800B9r.b;
                        if (textView2 != null) {
                            textView2.setText(data.LIZJ);
                            return;
                        }
                        return;
                    }
                    if (!(holder instanceof C287790B9q)) {
                        return;
                    }
                    C287790B9q c287790B9q = (C287790B9q) holder;
                    c287790B9q.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    String str = data.LIZIZ;
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        TextView textView3 = c287790B9q.b;
                        if (textView3 != null) {
                            textView3.setVisibility(8);
                        }
                        View view = c287790B9q.a;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                    } else {
                        TextView textView4 = c287790B9q.b;
                        if (textView4 != null) {
                            textView4.setText(data.LIZIZ);
                        }
                        TextView textView5 = c287790B9q.b;
                        if (textView5 != null) {
                            textView5.setVisibility(0);
                        }
                        View view2 = c287790B9q.a;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                    }
                    TextView textView6 = c287790B9q.c;
                    if (textView6 != null) {
                        textView6.setText(data.LIZJ);
                    }
                    try {
                        LiveImageUtils.loadImageWithRadius(c287790B9q.d, data.LIZLLL, 8);
                        LiveImageUtils.loadImageWithRadius(c287790B9q.e, data.LJ, 8);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.lin18.ui.lin53", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            };
            RecyclerView recyclerView = this.mListRv;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            }
            RecyclerView recyclerView2 = this.mListRv;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.mAdapter);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.lin18.ui.lin41", "inada", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            dismiss();
            ALogger.e("LinkVideoIntroduceDialog", thM1869exceptionOrNullimpl);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b79);
        this.mAnchorId = C1423605ax.LIZ();
    }

    private final void initView(View view) {
        int i;
        int i2;
        this.mLinkVideoBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ow2);
        this.mLinkVideoVg = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ow3);
        this.mListRv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ow5);
        this.mNavLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ry4);
        this.mBackIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp);
        Button button = this.mLinkVideoBtn;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS43S0100000_6(this, 293));
        }
        ImageView imageView = this.mBackIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 294));
        }
        ViewGroup viewGroup = this.mLinkVideoVg;
        int i3 = 0;
        if (viewGroup != null) {
            if (isShowOptLayout) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            viewGroup.setVisibility(i2);
        }
        ImageView imageView2 = this.mBackIv;
        if (imageView2 != null) {
            if (!isShowOptLayout) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
        }
        View view2 = this.mNavLine;
        if (view2 != null) {
            if (isShowOptLayout) {
                i3 = 8;
            }
            view2.setVisibility(i3);
        }
        RecyclerView recyclerView = this.mListRv;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS2S0100000_6(this, 15));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ILinkVideoTeaLog linkVideoTea;
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39fa, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initAdapter();
        setGravityBottom();
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (linkVideoTea = iRoomModuleService.getLinkVideoTea()) != null) {
            if (isShowOptLayout) {
                str = "auto_play";
            } else {
                str = "active_click";
            }
            linkVideoTea.showIntroduceShow(str, this.mAnchorId);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
