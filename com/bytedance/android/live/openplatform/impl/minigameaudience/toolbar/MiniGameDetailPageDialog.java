package com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar;

import X.C0B1Z;
import X.C0XNL;
import X.C1469280oEF;
import X.C1469520oEd;
import X.C1469540oEf;
import X.C1469550oEg;
import X.C268930AZc;
import X.C639570Ow4;
import X.C990003nD;
import X.InterfaceC1469140oE1;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAudienceServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameaudience.applog.AudienceMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.launch.AudienceLaunchMgContextService;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniGameDetailPageDialog extends CommonStandardBottomDialog {
    public static final C1469550oEg Companion = new Object() { // from class: X.0oEg
    };
    public final /* synthetic */ C639570Ow4 $$delegate_0;
    public MountedMiniGameSource entrySource;
    public HashMap<String, String> extraParams;
    public InterfaceC1469140oE1 miniGameAudienceService;
    public OpenPlatformContext openPlatformContext;
    public long showTimeStamp;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3ffb;
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public final InterfaceC1469140oE1 getMiniGameAudienceService() {
        return this.miniGameAudienceService;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dispose();
    }

    public final String getLocation() {
        MountedMiniGameSource mountedMiniGameSource = this.entrySource;
        if (mountedMiniGameSource == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entrySource");
            mountedMiniGameSource = null;
        }
        int i = C1469520oEd.LIZ[mountedMiniGameSource.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return C0B1Z.LIZ("mg_card");
        }
        return C0B1Z.LIZ("mg_link");
    }

    private final void initView() {
        OpenPlatformContext openPlatformContextLIZ;
        C1469540oEf c1469540oEf;
        String str;
        String str2;
        String str3;
        this.showTimeStamp = System.currentTimeMillis();
        OpenPlatformMgAudienceServiceImpl.Companion.getClass();
        C1469280oEF c1469280oEF = (C1469280oEF) OpenPlatformMgAudienceServiceImpl.diComponent;
        c1469280oEF.getClass();
        setMiniGameAudienceService(c1469280oEF.LIZ.LJFF.get());
        InterfaceC1469140oE1 interfaceC1469140oE1 = this.miniGameAudienceService;
        String str4 = null;
        if (interfaceC1469140oE1 != null) {
            openPlatformContextLIZ = interfaceC1469140oE1.LIZ();
        } else {
            openPlatformContextLIZ = null;
        }
        this.openPlatformContext = openPlatformContextLIZ;
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 982), 429), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(ReportExperiment.MASK_REPORT), 429));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
        View viewFindViewById = findViewById(R.id.c_x_res_0x7f0a19ab);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS67S0100000_30(this, 44));
        }
        View viewFindViewById2 = findViewById(R.id.sko);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new View.OnClickListener() { // from class: com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar.MiniGameDetailPageDialog.initView.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                    OpenPlatformContext openPlatformContext = MiniGameDetailPageDialog.this.openPlatformContext;
                    String simpleName = null;
                    if (openPlatformContext != null) {
                        AudienceLaunchMgContextService audienceLaunchMgContextService = (AudienceLaunchMgContextService) openPlatformContext.LIZIZ(AudienceLaunchMgContextService.class);
                        MountedMiniGameSource mountedMiniGameSource = MiniGameDetailPageDialog.this.entrySource;
                        if (mountedMiniGameSource == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("entrySource");
                            mountedMiniGameSource = null;
                        }
                        MiniGameDetailPageDialog miniGameDetailPageDialog = MiniGameDetailPageDialog.this;
                        audienceLaunchMgContextService.LJIIJ(mountedMiniGameSource, miniGameDetailPageDialog.extraParams, new ALambdaS914S0100000_30(miniGameDetailPageDialog, 983));
                    }
                    OpenPlatformContext openPlatformContext2 = MiniGameDetailPageDialog.this.openPlatformContext;
                    if (openPlatformContext2 != null) {
                        AudienceMiniGameAppLogContextService audienceMiniGameAppLogContextService = (AudienceMiniGameAppLogContextService) openPlatformContext2.LIZIZ(AudienceMiniGameAppLogContextService.class);
                        HashMap<String, String> map = new HashMap<>();
                        MiniGameDetailPageDialog miniGameDetailPageDialog2 = MiniGameDetailPageDialog.this;
                        map.put("location", miniGameDetailPageDialog2.getLocation());
                        map.put("click_type", "launch");
                        map.put("duration", String.valueOf(System.currentTimeMillis() - miniGameDetailPageDialog2.showTimeStamp));
                        miniGameDetailPageDialog2.addExtraParams(map);
                        audienceMiniGameAppLogContextService.LJIIIIZZ("mp_game_detail_click", map);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass4.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min39.to.MiniGameDetailPageDialog$initView$4", "com_bytedance_android_live_openplatform_impl_minigameaudience_toolbar_MiniGameDetailPageDialog$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        OpenPlatformContext openPlatformContext = this.openPlatformContext;
        if (openPlatformContext != null) {
            c1469540oEf = ((CandyToolbarContextService) openPlatformContext.LIZIZ(CandyToolbarContextService.class)).b;
        } else {
            c1469540oEf = null;
        }
        C268930AZc.LIZ("MiniGameDetailPageDialog", "candy toolbar service entranceInfo: " + c1469540oEf);
        if (c1469540oEf != null) {
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) findViewById(R.id.kke);
            if (simpleDraweeView != null) {
                simpleDraweeView.setImageURI(c1469540oEf.LJ);
            }
            SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) findViewById(R.id.jru);
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setImageURI(c1469540oEf.LJI());
            }
            TextView textView = (TextView) findViewById(R.id.jrw);
            if (textView != null) {
                textView.setText(c1469540oEf.LJII());
            }
            TextView textView2 = (TextView) findViewById(R.id.jr3);
            if (textView2 != null) {
                textView2.setText(c1469540oEf.LJIIIIZZ());
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(0);
            RecyclerView recyclerView = (RecyclerView) findViewById(R.id.jto);
            if (recyclerView != null) {
                recyclerView.setLayoutManager(linearLayoutManager);
            }
            final Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final List<String> listLJIIIZ = c1469540oEf.LJIIIZ();
            RecyclerView.Adapter<C990003nD> adapter = new RecyclerView.Adapter<C990003nD>(context, listLJIIIZ) { // from class: X.03nC
                public final Context a;
                public final List<String> b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    List<String> list = this.b;
                    if (list != null) {
                        return list.size();
                    }
                    return 0;
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.a = context;
                    this.b = listLJIIIZ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3ffa, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C990003nD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    String str5;
                    C990003nD holder = (C990003nD) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    View view = holder.a;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView3 = (TextView) view;
                    List<String> list = this.b;
                    if (list == null || (str5 = list.get(i)) == null) {
                        str5 = "";
                    }
                    textView3.setText(str5);
                }
            };
            RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.jto);
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(adapter);
            }
            List<String> listLJIIL = c1469540oEf.LJIIL();
            if (listLJIIL != null) {
                int size = listLJIIL.size();
                if (size >= 3) {
                    SimpleDraweeView simpleDraweeView3 = (SimpleDraweeView) findViewById(R.id._306_res_0x7f0ac2a3);
                    if (simpleDraweeView3 != null) {
                        List<String> listLJIIL2 = c1469540oEf.LJIIL();
                        if (listLJIIL2 != null) {
                            str3 = listLJIIL2.get(0);
                        } else {
                            str3 = null;
                        }
                        simpleDraweeView3.setImageURI(str3);
                    }
                    SimpleDraweeView simpleDraweeView4 = (SimpleDraweeView) findViewById(R.id._307_res_0x7f0ac2a4);
                    if (simpleDraweeView4 != null) {
                        List<String> listLJIIL3 = c1469540oEf.LJIIL();
                        if (listLJIIL3 != null) {
                            str2 = listLJIIL3.get(1);
                        } else {
                            str2 = null;
                        }
                        simpleDraweeView4.setImageURI(str2);
                    }
                    SimpleDraweeView simpleDraweeView5 = (SimpleDraweeView) findViewById(R.id._308_res_0x7f0ac2a5);
                    if (simpleDraweeView5 != null) {
                        List<String> listLJIIL4 = c1469540oEf.LJIIL();
                        if (listLJIIL4 != null) {
                            str4 = listLJIIL4.get(2);
                        }
                        simpleDraweeView5.setImageURI(str4);
                    }
                } else if (size == 2) {
                    SimpleDraweeView simpleDraweeView6 = (SimpleDraweeView) findViewById(R.id._306_res_0x7f0ac2a3);
                    if (simpleDraweeView6 != null) {
                        List<String> listLJIIL5 = c1469540oEf.LJIIL();
                        if (listLJIIL5 != null) {
                            str = listLJIIL5.get(0);
                        } else {
                            str = null;
                        }
                        simpleDraweeView6.setImageURI(str);
                    }
                    SimpleDraweeView simpleDraweeView7 = (SimpleDraweeView) findViewById(R.id._307_res_0x7f0ac2a4);
                    if (simpleDraweeView7 != null) {
                        List<String> listLJIIL6 = c1469540oEf.LJIIL();
                        if (listLJIIL6 != null) {
                            str4 = listLJIIL6.get(1);
                        }
                        simpleDraweeView7.setImageURI(str4);
                    }
                    ImageView imageView = (ImageView) findViewById(R.id._308_res_0x7f0ac2a5);
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                } else if (size == 1) {
                    SimpleDraweeView simpleDraweeView8 = (SimpleDraweeView) findViewById(R.id._306_res_0x7f0ac2a3);
                    if (simpleDraweeView8 != null) {
                        List<String> listLJIIL7 = c1469540oEf.LJIIL();
                        if (listLJIIL7 != null) {
                            str4 = listLJIIL7.get(0);
                        }
                        simpleDraweeView8.setImageURI(str4);
                    }
                    ImageView imageView2 = (ImageView) findViewById(R.id._307_res_0x7f0ac2a4);
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    ImageView imageView3 = (ImageView) findViewById(R.id._308_res_0x7f0ac2a5);
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                } else {
                    ImageView imageView4 = (ImageView) findViewById(R.id._306_res_0x7f0ac2a3);
                    if (imageView4 != null) {
                        imageView4.setVisibility(8);
                    }
                    ImageView imageView5 = (ImageView) findViewById(R.id._307_res_0x7f0ac2a4);
                    if (imageView5 != null) {
                        imageView5.setVisibility(8);
                    }
                    ImageView imageView6 = (ImageView) findViewById(R.id._308_res_0x7f0ac2a5);
                    if (imageView6 != null) {
                        imageView6.setVisibility(8);
                    }
                }
            }
            if (c1469540oEf.LIZJ() <= 0) {
                TextView textView3 = (TextView) findViewById(R.id._30k_res_0x7f0ac28d);
                if (textView3 != null) {
                    textView3.setText(getContext().getString(R.string.__res_0x7f11a8cb, getCountString(c1469540oEf.LJIIJJI())));
                }
            } else {
                TextView textView4 = (TextView) findViewById(R.id._30k_res_0x7f0ac28d);
                if (textView4 != null) {
                    textView4.setText(getContext().getString(R.string.__res_0x7f11a8cc, getCountString(c1469540oEf.LIZJ()), getCountString(c1469540oEf.LJIIJJI())));
                }
            }
        }
        OpenPlatformContext openPlatformContext2 = this.openPlatformContext;
        if (openPlatformContext2 != null) {
            AudienceMiniGameAppLogContextService audienceMiniGameAppLogContextService = (AudienceMiniGameAppLogContextService) openPlatformContext2.LIZIZ(AudienceMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("location", getLocation());
            addExtraParams(map);
            audienceMiniGameAppLogContextService.LJIIIIZZ("mp_game_detail_show", map);
        }
    }

    public final void setMiniGameAudienceService(InterfaceC1469140oE1 interfaceC1469140oE1) {
        this.miniGameAudienceService = interfaceC1469140oE1;
    }

    public final void addExtraParams(HashMap<String, String> map) {
        HashMap<String, String> map2 = this.extraParams;
        if (map2 != null) {
            map.putAll(map2);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameDetailPageDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0 = new C639570Ow4();
    }

    private final String getCountString(long j) {
        long j2 = 1000;
        if (j < j2) {
            return String.valueOf(j);
        }
        long j3 = 10000;
        if (j < j3) {
            StringBuilder sb = new StringBuilder(String.valueOf(j));
            sb.insert(1, Constants.ACCEPT_TIME_SEPARATOR_SP);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (j % j3 < j2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((int) (j / j3));
            sb2.append('w');
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 10000)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb3.append(str);
        sb3.append('w');
        return StringBuilderCache.release(sb3);
    }

    @JvmStatic
    public static final MiniGameDetailPageDialog newInstance(Context context, MountedMiniGameSource source, HashMap<String, String> map) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        MiniGameDetailPageDialog miniGameDetailPageDialog = new MiniGameDetailPageDialog(context);
        miniGameDetailPageDialog.entrySource = source;
        miniGameDetailPageDialog.extraParams = map;
        return miniGameDetailPageDialog;
    }
}
