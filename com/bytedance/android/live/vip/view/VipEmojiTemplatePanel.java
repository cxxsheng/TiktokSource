package com.bytedance.android.live.vip.view;

import X.C0Q6I;
import X.C1114620f0D;
import X.C1115270f1G;
import X.C1115740f21;
import X.C1148560fsx;
import X.C1148570fsy;
import X.C1148580fsz;
import X.C1148590ft0;
import X.C1148680ft9;
import X.C13432057j;
import X.C13434057l;
import X.C13435057m;
import X.C13436057n;
import X.C1621630sBy;
import X.C1638160scd;
import X.C17O1;
import X.C20936016pX;
import X.C21198317qk;
import X.C658270Pl8;
import X.InterfaceC1115010f0q;
import X.InterfaceC1115230f1C;
import X.InterfaceC1115280f1H;
import X.InterfaceC1115340f1N;
import X.InterfaceC1148610ft2;
import X.InterfaceC1236504ls;
import X.InterfaceC13431057i;
import X.InterfaceC1455400nrr;
import X.InterfaceC1461790o2A;
import X.InterfaceC20867216eR;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS62S0100000_25;
import Y.ATListenerS631S0100000_25;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bef.effectsdk.AssetResourceFinder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.vip.presenter.VipEmojiTemplatePresenter;
import com.bytedance.android.live.vip.view.VipEmojiTemplatePanel;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEStringStringPair;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.vesdk.VESDK;
import defpackage.v2;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VipEmojiTemplatePanel extends LiveDialogFragment implements InterfaceC1455400nrr, InterfaceC1115010f0q {
    public static final C1148570fsy Companion = new C1148570fsy();
    public static String TAG = "VipEmojiTemplatePanel";
    public ImageView aboutIcon;
    public TextView addBtn;
    public C13434057l bubbleAdapter;
    public List<C13436057n> bubbleData;
    public final LinearLayoutManager bubbleLayoutManager;
    public RecyclerView bubbleList;
    public TextView cancelBtn;
    public TextView chooseText;
    public TextView editTextNumber;
    public EditText emojiEditText;
    public boolean hasPortrait;
    public boolean hasText;
    public InterfaceC1148610ft2 imagePicker;
    public DouyinLoadingLayout loadingLayout;
    public final C1115740f21 onElementSelectListener;
    public final C1148590ft0 onGetPictureMethodListener;
    public RelativeLayout portraitLayout;
    public ImageView portraitThumb;
    public VipEmojiTemplatePresenter presenter;
    public SurfaceView previewView;
    public RecyclerView recommendScriptList;
    public C13432057j scriptAdapter;
    public List<String> scriptData;
    public final LinearLayoutManager scriptLayoutManager;
    public final int minLength = ((Number) C0Q6I.LIZIZ.getValue(null, C0Q6I.LIZ[0])).intValue();
    public String mRequestPage = "";
    public String mAuthorId = "";
    public boolean isDarkMode = true;

    @JvmStatic
    public static final VipEmojiTemplatePanel newInstance(String str, String str2, boolean z) {
        Companion.getClass();
        return C1148570fsy.LIZ(str, str2, z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_live_vip_view_VipEmojiTemplatePanel_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC1455400nrr
    public void onCanceled() {
    }

    @Override // X.InterfaceC1455400nrr
    public void onPicked(String filePath, String originDate, int i) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(originDate, "originDate");
    }

    @Override // X.InterfaceC1115010f0q
    public SurfaceView provideSurfaceView() {
        return this.previewView;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        dismissAllowingStateLoss();
        return super.onBackPressed();
    }

    @Override // X.InterfaceC1115010f0q
    public void dismissDownloadingDialog() {
        DouyinLoadingLayout douyinLoadingLayout = this.loadingLayout;
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.LIZJ();
        }
        DouyinLoadingLayout douyinLoadingLayout2 = this.loadingLayout;
        if (douyinLoadingLayout2 != null) {
            C1638160scd.LIZLLL(douyinLoadingLayout2);
        }
        DouyinLoadingLayout douyinLoadingLayout3 = this.loadingLayout;
        if (douyinLoadingLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(douyinLoadingLayout3, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        VipEmojiTemplatePresenter vipEmojiTemplatePresenter = this.presenter;
        if (vipEmojiTemplatePresenter != null) {
            vipEmojiTemplatePresenter.LJI.dispose();
            vipEmojiTemplatePresenter.LJIIJ = null;
            vipEmojiTemplatePresenter.LJIIJJI = null;
            Bitmap bitmap = vipEmojiTemplatePresenter.LJFF;
            if (bitmap != null) {
                bitmap.recycle();
            }
            NLEMediaSessionPublic nLEMediaSessionPublic = vipEmojiTemplatePresenter.LJIILL;
            if (nLEMediaSessionPublic != null) {
                ((C1114620f0D) nLEMediaSessionPublic.LIZLLL()).LJJJJZ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0ft0] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0f21] */
    public VipEmojiTemplatePanel() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        this.scriptLayoutManager = linearLayoutManager;
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getContext());
        linearLayoutManager2.setOrientation(0);
        this.bubbleLayoutManager = linearLayoutManager2;
        this.onElementSelectListener = new InterfaceC13431057i() { // from class: X.0f21
            @Override // X.InterfaceC13431057i
            public final void LIZIZ(int i) {
                String str;
                List<String> list = this.LIZ.scriptData;
                if (list == null || (str = list.get(i)) == null) {
                    str = "";
                }
                EditText editText = this.LIZ.emojiEditText;
                if (editText != null) {
                    editText.setText(str);
                }
                EditText editText2 = this.LIZ.emojiEditText;
                if (editText2 != null) {
                    editText2.setSelection(str.length());
                }
            }

            @Override // X.InterfaceC13431057i
            public final void LIZ(int i) {
                Long lValueOf;
                C13436057n c13436057n;
                this.LIZ.updateBubbleBorder(i, true);
                VipEmojiTemplatePanel vipEmojiTemplatePanel = this.LIZ;
                C13434057l c13434057l = vipEmojiTemplatePanel.bubbleAdapter;
                NLEEditor nLEEditor = null;
                if (c13434057l == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bubbleAdapter");
                    c13434057l = null;
                }
                vipEmojiTemplatePanel.updateBubbleBorder(c13434057l.c, false);
                C13434057l c13434057l2 = this.LIZ.bubbleAdapter;
                if (c13434057l2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bubbleAdapter");
                    c13434057l2 = null;
                }
                c13434057l2.c = i;
                VipEmojiTemplatePanel vipEmojiTemplatePanel2 = this.LIZ;
                VipEmojiTemplatePresenter vipEmojiTemplatePresenter = vipEmojiTemplatePanel2.presenter;
                if (vipEmojiTemplatePresenter != null) {
                    List<C13436057n> list = vipEmojiTemplatePanel2.bubbleData;
                    if (list != null && (c13436057n = list.get(i)) != null) {
                        lValueOf = Long.valueOf(c13436057n.LIZ);
                    } else {
                        lValueOf = null;
                    }
                    String type = String.valueOf(lValueOf);
                    Intrinsics.checkNotNullParameter(type, "type");
                    NLESegmentComposerFilter nLESegmentComposerFilter = vipEmojiTemplatePresenter.LJIILIIL;
                    if (nLESegmentComposerFilter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("composerFilter");
                        nLESegmentComposerFilter = null;
                    }
                    ArrayList<NLEStringStringPair> arrayListLJIJ = nLESegmentComposerFilter.LJIJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJIJ, "getRenderCacheStringss(...)");
                    Iterator<NLEStringStringPair> it = arrayListLJIJ.iterator();
                    while (it.hasNext()) {
                        NLEStringStringPair next = it.next();
                        if (Intrinsics.areEqual(next.LIZIZ(), "live_member_type")) {
                            next.LIZLLL(type);
                            NLEEditor nLEEditor2 = vipEmojiTemplatePresenter.LJIILJJIL;
                            if (nLEEditor2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("nleEditor");
                            } else {
                                nLEEditor = nLEEditor2;
                            }
                            nLEEditor.LIZJ();
                            return;
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
        };
        this.onGetPictureMethodListener = new InterfaceC1236504ls() { // from class: X.0ft0
            @Override // X.InterfaceC1236504ls
            public final void LIZ() {
                C1148560fsx.LIZJ(this.LIZ.mRequestPage, true);
                this.LIZ.pickPicture(true);
            }

            @Override // X.InterfaceC1236504ls
            public final void LIZIZ() {
                C1148560fsx.LIZJ(this.LIZ.mRequestPage, false);
                this.LIZ.pickPicture(false);
            }
        };
    }

    @Override // X.InterfaceC1115010f0q
    public void dismissWithToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        dismissDownloadingDialog();
        C21198317qk.LIZIZ(message, 0);
        dismiss();
    }

    private final void setLoadingText(String str) {
        TextView textView;
        DouyinLoadingLayout douyinLoadingLayout = this.loadingLayout;
        if (douyinLoadingLayout != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(douyinLoadingLayout, R.id.gb4)) != null) {
            textView.setText(str);
            C1638160scd.LJ(textView);
        }
    }

    @Override // X.InterfaceC1115010f0q
    public void onBubbleListUpdate(List<C13436057n> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.bubbleData = list;
        C13434057l c13434057l = new C13434057l(list, this.onElementSelectListener);
        this.bubbleAdapter = c13434057l;
        RecyclerView recyclerView = this.bubbleList;
        if (recyclerView != null) {
            recyclerView.setAdapter(c13434057l);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setSoftInputMode(32);
        }
        return dialogOnCreateDialog;
    }

    @Override // X.InterfaceC1455400nrr
    public void onError(String str) {
        C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11b7a7), 0);
        InterfaceC1115340f1N.a3.getClass();
        ALogger.e("VipEmojiTemplatePanel", str);
    }

    @Override // X.InterfaceC1115010f0q
    public void onScriptListUpdate(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.scriptData = list;
        C13432057j c13432057j = new C13432057j(list, this.onElementSelectListener, this.isDarkMode);
        this.scriptAdapter = c13432057j;
        RecyclerView recyclerView = this.recommendScriptList;
        if (recyclerView != null) {
            recyclerView.setAdapter(c13432057j);
        }
    }

    @Override // X.InterfaceC1115010f0q
    public void showDownloadingDialog(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setLoadingText(text);
        DouyinLoadingLayout douyinLoadingLayout = this.loadingLayout;
        if (douyinLoadingLayout != null) {
            C1638160scd.LJ(douyinLoadingLayout);
        }
        DouyinLoadingLayout douyinLoadingLayout2 = this.loadingLayout;
        if (douyinLoadingLayout2 != null) {
            douyinLoadingLayout2.LIZIZ();
        }
        DouyinLoadingLayout douyinLoadingLayout3 = this.loadingLayout;
        if (douyinLoadingLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(douyinLoadingLayout3, new View.OnClickListener() { // from class: X.04ei
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1192104ei.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1192104ei viewOnClickListenerC1192104ei, View view) {
                    String simpleName;
                    viewOnClickListenerC1192104ei.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1192104ei.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.vip.v.VipEmojiTemplatePanel$showDownloadingDialog$1", "com_bytedance_android_live_vip_view_VipEmojiTemplatePanel$showDownloadingDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
    }

    @Override // X.InterfaceC1115010f0q
    public void onPortraitUpdate(Drawable drawable) {
        TextView textView;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ImageView imageView = this.portraitThumb;
        if (imageView != null) {
            imageView.setBackground(drawable);
        }
        ImageView imageView2 = this.portraitThumb;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        TextView textView2 = this.chooseText;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        this.hasPortrait = true;
        if (this.hasText && (textView = this.addBtn) != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062359));
        }
    }

    public final void pickPicture(boolean z) {
        if (this.imagePicker == null) {
            IRevBroadcastService iRevBroadcastService = (IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class);
            int i = this.minLength;
            this.imagePicker = iRevBroadcastService.Ln0(this, i, i, i, i, this);
        }
        InterfaceC1148610ft2 interfaceC1148610ft2 = this.imagePicker;
        if (interfaceC1148610ft2 != null) {
            interfaceC1148610ft2.LIZ(this.mRequestPage, z);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("requestPage");
            String str = "";
            if (string == null) {
                string = "";
            }
            this.mRequestPage = string;
            String string2 = arguments.getString("authorId");
            if (string2 != null) {
                str = string2;
            }
            this.mAuthorId = str;
            this.isDarkMode = arguments.getBoolean("darkMode");
        }
        setNoTitleAndCancelOutside(true);
        setStyle(1, R.style.__res_0x7f120c0d);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0ft4
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        this.presenter = new VipEmojiTemplatePresenter(this, this.mRequestPage, this.mAuthorId, activity);
    }

    private final void bindViewsById(View view) {
        this.cancelBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c18);
        this.addBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kj);
        this.aboutIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pz);
        this.previewView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ugq);
        this.portraitLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uct);
        this.portraitThumb = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uc__res_0x7f0a85e0);
        this.chooseText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dke);
        this.emojiEditText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hls);
        this.editTextNumber = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0co_res_0x7f0aabcf);
        this.recommendScriptList = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wyr);
        this.bubbleList = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cri);
        this.loadingLayout = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hjv);
    }

    private final void initView(View view) {
        SurfaceHolder holder;
        bindViewsById(view);
        SurfaceView surfaceView = this.previewView;
        if (surfaceView != null) {
            surfaceView.setZOrderOnTop(true);
        }
        SurfaceView surfaceView2 = this.previewView;
        if (surfaceView2 != null && (holder = surfaceView2.getHolder()) != null) {
            holder.setFormat(-2);
        }
        RecyclerView recyclerView = this.recommendScriptList;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.scriptLayoutManager);
        }
        RecyclerView recyclerView2 = this.bubbleList;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.bubbleLayoutManager);
        }
        TextView textView = this.editTextNumber;
        if (textView != null) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b79e);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            String str = String.format(strLJJIII, Arrays.copyOf(new Object[]{0}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        TextView textView2 = this.cancelBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 520));
        }
        TextView textView3 = this.addBtn;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS62S0100000_25(this, 0));
        }
        ImageView imageView = this.aboutIcon;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS41S0100000_3(this, 95));
        }
        RelativeLayout relativeLayout = this.portraitLayout;
        if (relativeLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS62S0100000_25(this, 1));
        }
        EditText editText = this.emojiEditText;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0f20
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                    TextView textView4;
                    Intrinsics.checkNotNullParameter(s, "s");
                    TextView textView5 = this.a.editTextNumber;
                    if (textView5 != null) {
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b79e);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                        String str2 = String.format(strLJJIII2, Arrays.copyOf(new Object[]{Integer.valueOf(s.length())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        textView5.setText(str2);
                    }
                    VipEmojiTemplatePresenter vipEmojiTemplatePresenter = this.a.presenter;
                    if (vipEmojiTemplatePresenter != null) {
                        String text = s.toString();
                        Intrinsics.checkNotNullParameter(text, "text");
                        NLESegmentComposerFilter nLESegmentComposerFilter = vipEmojiTemplatePresenter.LJIILIIL;
                        NLEEditor nLEEditor = null;
                        if (nLESegmentComposerFilter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("composerFilter");
                            nLESegmentComposerFilter = null;
                        }
                        ArrayList<NLEStringStringPair> arrayListLJIJ = nLESegmentComposerFilter.LJIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJIJ, "getRenderCacheStringss(...)");
                        Iterator<NLEStringStringPair> it = arrayListLJIJ.iterator();
                        while (it.hasNext()) {
                            NLEStringStringPair next = it.next();
                            if (Intrinsics.areEqual(next.LIZIZ(), "live_member_phrase")) {
                                next.LIZLLL(text);
                                NLEEditor nLEEditor2 = vipEmojiTemplatePresenter.LJIILJJIL;
                                if (nLEEditor2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("nleEditor");
                                } else {
                                    nLEEditor = nLEEditor2;
                                }
                                nLEEditor.LIZJ();
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    if (s.length() > 0) {
                        VipEmojiTemplatePanel vipEmojiTemplatePanel = this.a;
                        vipEmojiTemplatePanel.hasText = true;
                        if (vipEmojiTemplatePanel.hasPortrait && (textView4 = vipEmojiTemplatePanel.addBtn) != null) {
                            textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062359));
                            return;
                        }
                        return;
                    }
                    VipEmojiTemplatePanel vipEmojiTemplatePanel2 = this.a;
                    vipEmojiTemplatePanel2.hasText = false;
                    TextView textView6 = vipEmojiTemplatePanel2.addBtn;
                    if (textView6 == null) {
                        return;
                    }
                    textView6.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062357));
                }
            });
        }
        EditText editText2 = this.emojiEditText;
        if (editText2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText2, new ATListenerS631S0100000_25(this, 0));
        }
        EditText editText3 = this.emojiEditText;
        if (editText3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(editText3, new ACListenerS62S0100000_25(this, 2));
        }
    }

    @Override // X.InterfaceC1455400nrr
    public void onCustomEmojiPicked(String filePath, int i) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
    }

    public final void updateBubbleBorder(int i, boolean z) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int i2;
        RecyclerView recyclerView = this.bubbleList;
        if (recyclerView != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) != null) {
            View view = ((C13435057m) viewHolderFindViewHolderForAdapterPosition).a;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    @Override // X.InterfaceC1455400nrr
    public void onVipEmojiTemplatePicked(Drawable drawable, String fileName) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        onPortraitUpdate(drawable);
        VipEmojiTemplatePresenter vipEmojiTemplatePresenter = this.presenter;
        if (vipEmojiTemplatePresenter != null) {
            File file = new File(((C17O1) C658270Pl8.LIZ(C17O1.class)).pM0(vipEmojiTemplatePresenter.LIZLLL), fileName);
            if (file.exists()) {
                NLESegmentComposerFilter nLESegmentComposerFilter = vipEmojiTemplatePresenter.LJIILIIL;
                NLEEditor nLEEditor = null;
                if (nLESegmentComposerFilter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("composerFilter");
                    nLESegmentComposerFilter = null;
                }
                ArrayList<NLEStringStringPair> arrayListLJIJ = nLESegmentComposerFilter.LJIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJIJ, "getRenderCacheStringss(...)");
                Iterator<NLEStringStringPair> it = arrayListLJIJ.iterator();
                while (it.hasNext()) {
                    NLEStringStringPair next = it.next();
                    if (Intrinsics.areEqual(next.LIZIZ(), "live_member_avatar_path")) {
                        next.LIZLLL(file.getAbsolutePath());
                        NLEEditor nLEEditor2 = vipEmojiTemplatePresenter.LJIILJJIL;
                        if (nLEEditor2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("nleEditor");
                        } else {
                            nLEEditor = nLEEditor2;
                        }
                        nLEEditor.LIZJ();
                        return;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0f19] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0f18] */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        VipEmojiTemplatePresenter vipEmojiTemplatePresenter = this.presenter;
        if (vipEmojiTemplatePresenter != null) {
            vipEmojiTemplatePresenter.LIZIZ();
        }
        final VipEmojiTemplatePresenter vipEmojiTemplatePresenter2 = this.presenter;
        if (vipEmojiTemplatePresenter2 != null) {
            VESDK.setEffectResourceFinder(new AssetResourceFinder(C1621630sBy.LJI().getAssets(), "model/"));
            final C1115270f1G effectManager = ((IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class)).getEffectManager();
            vipEmojiTemplatePresenter2.LJIIJ = new InterfaceC1115280f1H() { // from class: X.0f19
                @Override // X.InterfaceC1115280f1H
                public final void LIZJ(C1115210f1A effect) {
                    Intrinsics.checkNotNullParameter(effect, "effect");
                }

                @Override // X.InterfaceC1115280f1H
                public final void LIZIZ(C1115210f1A response) throws IOException {
                    Intrinsics.checkNotNullParameter(response, "response");
                    vipEmojiTemplatePresenter2.LIZ(response.LIZ());
                    vipEmojiTemplatePresenter2.LIZ.dismissDownloadingDialog();
                }

                @Override // X.InterfaceC1115280f1H
                public final void LIZ(C1115210f1A failedEffect, C1115290f1I e) {
                    Intrinsics.checkNotNullParameter(failedEffect, "failedEffect");
                    Intrinsics.checkNotNullParameter(e, "e");
                    vipEmojiTemplatePresenter2.LIZJ(e.LIZ());
                }
            };
            vipEmojiTemplatePresenter2.LJIIJJI = new InterfaceC1115230f1C() { // from class: X.0f18
                @Override // X.InterfaceC1115230f1C
                public final void LIZ(C1115290f1I e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    vipEmojiTemplatePresenter2.LIZJ(e.LIZ());
                }

                @Override // X.InterfaceC1115230f1C
                public final void onSuccess(List<InterfaceC1115240f1D> response) throws IOException {
                    Intrinsics.checkNotNullParameter(response, "response");
                    if ((!response.isEmpty()) && !effectManager.LIZ((InterfaceC1115240f1D) ((ArrayList) response).get(0))) {
                        InterfaceC1115220f1B interfaceC1115220f1B = effectManager;
                        VipEmojiTemplatePresenter vipEmojiTemplatePresenter3 = vipEmojiTemplatePresenter2;
                        interfaceC1115220f1B.LIZIZ(vipEmojiTemplatePresenter3.LJIIL, vipEmojiTemplatePresenter3.LJIIJ);
                        InterfaceC1115010f0q interfaceC1115010f0q = vipEmojiTemplatePresenter2.LIZ;
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b7a0);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        interfaceC1115010f0q.showDownloadingDialog(strLJJIII);
                        return;
                    }
                    vipEmojiTemplatePresenter2.LIZ(((InterfaceC1115240f1D) ((ArrayList) response).get(0)).LIZ());
                }
            };
            effectManager.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(vipEmojiTemplatePresenter2.LJIIL), vipEmojiTemplatePresenter2.LJIIJJI);
        }
        String requestPage = this.mRequestPage;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", requestPage));
        if (!C1148560fsx.LIZ()) {
            mapMutableMapOf.put("anchor_id", C1148560fsx.LIZIZ());
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_livevip_sample_emoji_edit_page_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public void com_bytedance_android_live_vip_view_VipEmojiTemplatePanel_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        InterfaceC1148610ft2 interfaceC1148610ft2 = this.imagePicker;
        if (interfaceC1148610ft2 != null) {
            interfaceC1148610ft2.onActivityResult(i, i2, intent);
        }
    }

    @Override // X.InterfaceC1455400nrr
    public void onCustomPanelPicked(String portrait, String background, String message) {
        Intrinsics.checkNotNullParameter(portrait, "portrait");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!this.isDarkMode) {
            i = R.layout.__res_0x7f0d3ac9;
        } else {
            i = R.layout.__res_0x7f0d3aca;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
