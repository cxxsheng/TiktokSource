package com.bytedance.android.livesdk.interactivity.publicscreen.widget;

import X.AbstractC1587520rIx;
import X.AbstractC1588580rKf;
import X.AbstractC212611182c;
import X.AnonymousClass0671;
import X.C079C;
import X.C07YI;
import X.C1364340lUz;
import X.C1460470o02;
import X.C1472090oIm;
import X.C1483580obJ;
import X.C1529005rx;
import X.C1539405td;
import X.C1549205vD;
import X.C1576860r1l;
import X.C1578090r3k;
import X.C1578230r3y;
import X.C1581580r9N;
import X.C1587820rJR;
import X.C1588690rKq;
import X.C1588740rKv;
import X.C1588900rLB;
import X.C1589570rMG;
import X.C1589610rMK;
import X.C1589660rMP;
import X.C1590660rO1;
import X.C1590750rOA;
import X.C1590770rOC;
import X.C1590820rOH;
import X.C1590900rOP;
import X.C1590920rOR;
import X.C1590960rOV;
import X.C1590970rOW;
import X.C1590990rOY;
import X.C1591000rOZ;
import X.C1591180rOr;
import X.C1591200rOt;
import X.C1591230rOw;
import X.C1591270rP0;
import X.C1591370rPA;
import X.C1591440rPH;
import X.C1591610rPY;
import X.C1592520rR1;
import X.C1592660rRF;
import X.C1592680rRH;
import X.C1592700rRJ;
import X.C1593260rSD;
import X.C1593930rTI;
import X.C1596210rWy;
import X.C1606980roL;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C1659406Uz;
import X.C1674706aM;
import X.C1869107Dq;
import X.C1EUQ;
import X.C1GQ6;
import X.C267410ATg;
import X.C274780Aj3;
import X.C289910BHu;
import X.C944170aZI;
import X.C944720aaB;
import X.InterfaceC1162204Zt;
import X.InterfaceC1385405Np;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1584170rDY;
import X.InterfaceC1586970rI4;
import X.InterfaceC1587000rI7;
import X.InterfaceC1589440rM3;
import X.InterfaceC1589810rMe;
import X.InterfaceC1590720rO7;
import X.InterfaceC1591300rP3;
import X.InterfaceC1591810rPs;
import X.InterfaceC1593270rSE;
import X.InterfaceC1597590rZC;
import X.InterfaceC1702406ep;
import X.InterfaceC834780Wi9;
import X.InterfaceC918970Zue;
import X.RunnableC1590690rO4;
import Y.ACListenerS69S0100000_32;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS189S0000000_32;
import Y.AConsumerS283S0200000_32;
import Y.AObjectS11S0001000_7;
import Y.AObjectS199S0200000_32;
import Y.AObjectS39S0000000_32;
import Y.ARunnableS368S0100000_32;
import Y.ASListenerS21S0100000_32;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.style.CharacterStyle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IOfficialChannelForAnchorMessage;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.ITextPieceTextImage;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.IWidgetShowCallback;
import com.bytedance.android.live.liveinteract.api.chatroom.event.LinkInRoomAudioEvent;
import com.bytedance.android.live.liveinteract.api.chatroom.interact.LiveInRoomVideoChangeEvent;
import com.bytedance.android.live.room.api.panel.PanelCoverListener;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.FullDialogHoverEvent;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.LiveMessageRefreshLayout;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.entity.DisplayTimeRecorder;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatDescNode;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.ui.PublicScreenTextMessageFrameLayout;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.publicscreen.highlight.PSHighLightContainer;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.strategy.SelectedMsgBuffer;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.LiveMessageLoaderTip;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenTopLayout;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.RiskAdviseView;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.TextMessageLayoutManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class TextMessageWidget extends AbstractC1588580rKf implements InterfaceC1589810rMe, InterfaceC1385405Np, Observer<KVData>, WeakHandler.IHandler, IWidgetShowCallback, InterfaceC1593270rSE {
    public static boolean b1;
    public boolean A;
    public boolean B;
    public boolean C;
    public LayoutInflater D;
    public FrameLayout E;
    public ViewGroup F;
    public RiskAdviseView G;
    public LiveMessageRefreshLayout H;
    public final int H0;
    public C1659406Uz I;

    /* renamed from: J, reason: collision with root package name */
    public final C1590900rOP f6660J;
    public LiveMessageLoaderTip K;
    public ViewGroup L;
    public int L0;
    public final boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6661O;
    public boolean P;
    public final C1593930rTI P0;
    public C1364340lUz Q;
    public boolean R;
    public boolean S;
    public long T;
    public final ARunnableS368S0100000_32 U;
    public C1591000rOZ V;
    public boolean V0;
    public InterfaceC1597590rZC W;

    /* renamed from: X, reason: collision with root package name */
    public PSHighLightContainer f6662X;

    /* renamed from: Y, reason: collision with root package name */
    public C1590920rOR f6663Y;
    public final boolean Z;
    public final WeakHandler f;
    public Boolean g;
    public View h;
    public PublicScreenTopLayout i;
    public TextView j;
    public FrameLayout k;
    public C1590660rO1 l;

    /* renamed from: m, reason: collision with root package name */
    public C1590750rOA f6664m;
    public ListScrollState n;
    public LiveMessageRecyclerView o;
    public C1588900rLB p;
    public TextMessageLayoutManager q;
    public InterfaceC1590720rO7 r;
    public C1472090oIm s;

    /* renamed from: t, reason: collision with root package name */
    public C267410ATg f6665t;
    public C1589660rMP u;
    public final C1590960rOV v;
    public int w;
    public int x;
    public long y;
    public IRoom z;

    public enum ListScrollState {
        NORMAL,
        FOCUS
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Bc() {
        return C1593260rSD.LIZIZ(this);
    }

    @Override // X.InterfaceC1589810rMe
    public final void EQ0() {
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Wb() {
        return C1593260rSD.LIZJ(this);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d412a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a149";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.InterfaceC1593270rSE
    public final String na() {
        return "TextMessageWidget";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    public void onEvent(C1529005rx c1529005rx) {
    }

    @Override // com.bytedance.android.live.core.widget.IWidgetShowCallback
    public final void onHide() {
        this.C = false;
    }

    @Override // X.AbstractC1588580rKf, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 309;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return this.g;
    }

    @Override // X.InterfaceC1589810rMe
    public final boolean isShow() {
        return this.C;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void slideRecyclerListToEnd() {
        Kg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        super.onClear();
        this.o.setAdapter(null);
        QmiHandler.removeCallbacksAndMessages2(this.f, null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.f6660J.LIZIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final Boolean recylerViewIsBottom() {
        return Boolean.valueOf(!this.o.canScrollVertically(1));
    }

    public final void th() {
        ListScrollState listScrollState = this.n;
        ListScrollState listScrollState2 = ListScrollState.FOCUS;
        if (listScrollState != listScrollState2) {
            wh(listScrollState2);
            this.A = false;
        }
    }

    @Override // X.InterfaceC1589810rMe
    public final void RF0() {
        LiveMessageRecyclerView liveMessageRecyclerView = this.o;
        if (liveMessageRecyclerView != null && liveMessageRecyclerView.getChildCount() > 0) {
            va(this.o.getChildCount());
        }
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.T > 200) {
            Lg("getContentView", "Unknown visibility", false);
            this.T = jCurrentTimeMillis;
        }
        return this.contentView;
    }

    static {
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
        ((HashSet) C1596210rWy.LIZLLL).add(new InterfaceC1586970rI4() { // from class: X.0rWi
            @Override // X.InterfaceC1586970rI4
            public final List<CharacterStyle> LIZ(RenderPiece renderPiece, final Drawable drawable) {
                Intrinsics.checkNotNullParameter(renderPiece, "renderPiece");
                if (drawable == null || renderPiece.getType() != PieceType.IMAGE.getPieceType() || !(renderPiece.getImageValue() instanceof ITextPieceTextImage)) {
                    return null;
                }
                ITextPieceImage imageValue = renderPiece.getImageValue();
                Intrinsics.checkNotNull(imageValue, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ITextPieceTextImage iTextPieceTextImage = (ITextPieceTextImage) imageValue;
                ArrayList arrayList = new ArrayList();
                int textType = iTextPieceTextImage.getTextType();
                final boolean z = true;
                if (textType != 1) {
                    if (textType != 2) {
                        if (textType != 3) {
                            if (textType == 4) {
                                final String textContent = iTextPieceTextImage.getTextContent();
                                Intrinsics.checkNotNullExpressionValue(textContent, "getTextContent(...)");
                                final int textColor = iTextPieceTextImage.getTextColor();
                                arrayList.add(new C1597150rYU(textColor, drawable, textContent, z) { // from class: X.0rYY
                                    public static final Paint e = new Paint();
                                    public final String b;
                                    public final int c;
                                    public final boolean d;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(drawable);
                                        Intrinsics.checkNotNullParameter(textContent, "contentText");
                                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                                        this.b = textContent;
                                        this.c = textColor;
                                        this.d = z;
                                        Paint paint = e;
                                        paint.setStyle(Paint.Style.FILL_AND_STROKE);
                                        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                                    }

                                    @Override // X.C1597000rYF, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                                    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                                        float f2;
                                        int iLIZIZ;
                                        float f3;
                                        float fLIZIZ;
                                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                                        Intrinsics.checkNotNullParameter(paint, "paint");
                                        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                                        int iWidth = getDrawable().getBounds().width();
                                        int iHeight = getDrawable().getBounds().height();
                                        Paint paint2 = e;
                                        float f4 = iHeight;
                                        if (this.d) {
                                            f2 = 0.54f;
                                        } else {
                                            f2 = 0.57f;
                                        }
                                        paint2.setTextSize(f2 * f4);
                                        paint2.setColor(this.c);
                                        float fMeasureText = paint2.measureText(this.b);
                                        if (this.d) {
                                            iLIZIZ = (int) C1621630sBy.LIZIZ(30.0f);
                                        } else {
                                            iLIZIZ = iWidth - iHeight;
                                        }
                                        float f5 = iLIZIZ;
                                        if (fMeasureText > f5) {
                                            fMeasureText = f5;
                                        }
                                        if (this.d) {
                                            f3 = (((i4 + paint.getFontMetricsInt().ascent) + ((iHeight - (paint2.getFontMetricsInt().descent - paint2.getFontMetricsInt().ascent)) * 0.5f)) - paint2.getFontMetricsInt().ascent) - 0.5f;
                                            fLIZIZ = f + C1621630sBy.LIZIZ(17.0f) + ((f5 - fMeasureText) * 0.5f);
                                        } else {
                                            f3 = ((((((paint.getFontMetricsInt().descent + i4) + i4) + paint.getFontMetricsInt().ascent) / 2) - (iHeight / 2)) + (((iHeight - paint2.getFontMetricsInt().descent) + paint2.getFontMetricsInt().ascent) * 0.5f)) - paint2.getFontMetricsInt().ascent;
                                            fLIZIZ = f + f4 + ((f5 - fMeasureText) * 0.5f);
                                            if (fLIZIZ - f4 >= 4.0f) {
                                                fLIZIZ -= 4.0f;
                                            }
                                        }
                                        canvas.drawText(this.b, fLIZIZ, f3, paint2);
                                    }
                                });
                            }
                            return arrayList;
                        }
                        final String textContent2 = iTextPieceTextImage.getTextContent();
                        Intrinsics.checkNotNullExpressionValue(textContent2, "getTextContent(...)");
                        final int textColor2 = iTextPieceTextImage.getTextColor();
                        arrayList.add(new C1597150rYU(textColor2, drawable, textContent2) { // from class: X.0rYZ
                            public static final Paint d = new Paint();
                            public final String b;
                            public final int c;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(drawable);
                                Intrinsics.checkNotNullParameter(textContent2, "contentText");
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                                this.b = textContent2;
                                this.c = textColor2;
                                Paint paint = d;
                                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                                paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                            }

                            @Override // X.C1597000rYF, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                            public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                Intrinsics.checkNotNullParameter(paint, "paint");
                                super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                                int iWidth = getDrawable().getBounds().width();
                                int iHeight = getDrawable().getBounds().height();
                                Paint paint2 = d;
                                paint2.setTextSize(C1621630sBy.LIZJ(8.0f));
                                paint2.setColor(this.c);
                                float fMeasureText = paint2.measureText(this.b);
                                float f2 = iWidth;
                                if (fMeasureText > f2) {
                                    fMeasureText = f2;
                                }
                                canvas.drawText(this.b, f + ((f2 - fMeasureText) * 0.5f), ((((((paint.getFontMetricsInt().descent + i4) + i4) + paint.getFontMetricsInt().ascent) / 2) - (iHeight / 2)) + (((iHeight - paint2.getFontMetricsInt().descent) + paint2.getFontMetricsInt().ascent) * 0.5f)) - paint2.getFontMetricsInt().ascent, paint2);
                            }
                        });
                        return arrayList;
                    }
                    final String textContent3 = iTextPieceTextImage.getTextContent();
                    Intrinsics.checkNotNullExpressionValue(textContent3, "getTextContent(...)");
                    final int textColor3 = iTextPieceTextImage.getTextColor();
                    arrayList.add(new C1597150rYU(textColor3, drawable, textContent3) { // from class: X.0rYa
                        public static final Paint d = new Paint();
                        public final String b;
                        public final int c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(drawable);
                            Intrinsics.checkNotNullParameter(textContent3, "contentText");
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            this.b = textContent3;
                            this.c = textColor3;
                            Paint paint = d;
                            paint.setStyle(Paint.Style.FILL_AND_STROKE);
                            paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                        }

                        @Override // X.C1597000rYF, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                        public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                            Intrinsics.checkNotNullParameter(canvas, "canvas");
                            Intrinsics.checkNotNullParameter(paint, "paint");
                            super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                            int iWidth = getDrawable().getBounds().width();
                            int iHeight = getDrawable().getBounds().height();
                            Paint paint2 = d;
                            float f2 = iHeight;
                            paint2.setTextSize(0.47f * f2);
                            paint2.setColor(this.c);
                            float fMeasureText = paint2.measureText(this.b);
                            float f3 = iWidth - iHeight;
                            if (fMeasureText > f3) {
                                fMeasureText = f3;
                            }
                            canvas.drawText(this.b, f + f2 + ((f3 - fMeasureText) * 0.4f), ((((((paint.getFontMetricsInt().descent + i4) + i4) + paint.getFontMetricsInt().ascent) / 2) - (iHeight / 2)) + (((iHeight - paint2.getFontMetricsInt().descent) + paint2.getFontMetricsInt().ascent) * 0.65f)) - paint2.getFontMetricsInt().ascent, paint2);
                        }
                    });
                    return arrayList;
                }
                final String textContent4 = iTextPieceTextImage.getTextContent();
                Intrinsics.checkNotNullExpressionValue(textContent4, "getTextContent(...)");
                final int textColor4 = iTextPieceTextImage.getTextColor();
                final boolean z2 = false;
                arrayList.add(new C1597150rYU(textColor4, drawable, textContent4, z2) { // from class: X.0rYY
                    public static final Paint e = new Paint();
                    public final String b;
                    public final int c;
                    public final boolean d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(drawable);
                        Intrinsics.checkNotNullParameter(textContent4, "contentText");
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        this.b = textContent4;
                        this.c = textColor4;
                        this.d = z2;
                        Paint paint = e;
                        paint.setStyle(Paint.Style.FILL_AND_STROKE);
                        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                    }

                    @Override // X.C1597000rYF, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                        float f2;
                        int iLIZIZ;
                        float f3;
                        float fLIZIZ;
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                        int iWidth = getDrawable().getBounds().width();
                        int iHeight = getDrawable().getBounds().height();
                        Paint paint2 = e;
                        float f4 = iHeight;
                        if (this.d) {
                            f2 = 0.54f;
                        } else {
                            f2 = 0.57f;
                        }
                        paint2.setTextSize(f2 * f4);
                        paint2.setColor(this.c);
                        float fMeasureText = paint2.measureText(this.b);
                        if (this.d) {
                            iLIZIZ = (int) C1621630sBy.LIZIZ(30.0f);
                        } else {
                            iLIZIZ = iWidth - iHeight;
                        }
                        float f5 = iLIZIZ;
                        if (fMeasureText > f5) {
                            fMeasureText = f5;
                        }
                        if (this.d) {
                            f3 = (((i4 + paint.getFontMetricsInt().ascent) + ((iHeight - (paint2.getFontMetricsInt().descent - paint2.getFontMetricsInt().ascent)) * 0.5f)) - paint2.getFontMetricsInt().ascent) - 0.5f;
                            fLIZIZ = f + C1621630sBy.LIZIZ(17.0f) + ((f5 - fMeasureText) * 0.5f);
                        } else {
                            f3 = ((((((paint.getFontMetricsInt().descent + i4) + i4) + paint.getFontMetricsInt().ascent) / 2) - (iHeight / 2)) + (((iHeight - paint2.getFontMetricsInt().descent) + paint2.getFontMetricsInt().ascent) * 0.5f)) - paint2.getFontMetricsInt().ascent;
                            fLIZIZ = f + f4 + ((f5 - fMeasureText) * 0.5f);
                            if (fLIZIZ - f4 >= 4.0f) {
                                fLIZIZ -= 4.0f;
                            }
                        }
                        canvas.drawText(this.b, fLIZIZ, f3, paint2);
                    }
                });
                return arrayList;
            }
        });
        ((HashMap) C1596210rWy.LJI.LIZ).put(InterfaceC1591300rP3.class, new InterfaceC1591300rP3() { // from class: X.0ngL
            @Override // X.InterfaceC1591300rP3
            public final boolean LIZ(String str) {
                boolean zHandle = ((IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class)).handle(C1621630sBy.LJI(), str);
                if (!zHandle) {
                    TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("on message schema jump failed for schema :\n");
                    sb.append(str);
                    TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
                }
                return zHandle;
            }
        });
    }

    public final void Kg() {
        C1588900rLB c1588900rLB;
        LiveMessageRecyclerView liveMessageRecyclerView = this.o;
        if (liveMessageRecyclerView != null && (c1588900rLB = this.p) != null) {
            if (b1) {
                liveMessageRecyclerView.scrollToPosition(c1588900rLB.getItemCount() - 1);
            } else {
                liveMessageRecyclerView.smoothScrollToPosition(c1588900rLB.getItemCount() - 1);
            }
            this.x = this.p.getItemCount() - 1;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        C1590900rOP c1590900rOP = this.f6660J;
        Iterator<AbstractC1587520rIx<?>> it = c1590900rOP.LIZ.iterator();
        while (it.hasNext()) {
            DisplayTimeRecorder displayTimeRecorder = it.next().LJJIJ().LIZ;
            if (displayTimeRecorder != null) {
                displayTimeRecorder.LIZ(C1591270rP0.LIZ);
            }
        }
        c1590900rOP.LIZ.clear();
    }

    @Override // com.bytedance.android.live.core.widget.IWidgetShowCallback
    public final void onShow() {
        this.C = true;
        if (this.p != null) {
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            new AObjectS39S0000000_32(25);
            InterfaceC1590720rO7 interfaceC1590720rO7 = this.r;
            if (interfaceC1590720rO7 != null) {
                this.p.b = interfaceC1590720rO7.getMessageList();
            }
            C1590920rOR c1590920rOR = this.f6663Y;
            if (c1590920rOR != null) {
                c1590920rOR.LIZ(this.p);
            }
            Kg();
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0rTI] */
    public TextMessageWidget() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "TextMessageWidget_<init>_mHandler");
        this.f = weakHandler;
        this.g = Boolean.FALSE;
        this.n = ListScrollState.NORMAL;
        this.v = new C1590960rOV();
        this.w = 0;
        this.x = 0;
        this.y = 0L;
        this.A = false;
        this.B = false;
        this.C = true;
        this.f6660J = new C1590900rOP();
        this.M = new SettingKey<Boolean>() { // from class: X.081Q
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue();
        this.N = false;
        this.f6661O = false;
        this.P = false;
        this.R = false;
        this.S = false;
        this.T = 0L;
        this.U = new ARunnableS368S0100000_32(this, 7);
        C1591200rOt c1591200rOt = C1591200rOt.LIZ;
        this.Z = c1591200rOt.getValue().LIZLLL;
        this.H0 = c1591200rOt.getValue().LJ;
        this.L0 = 0;
        this.P0 = new PanelCoverListener() { // from class: X.0rTI
            @Override // X.InterfaceC1596740rXp
            public final String getName() {
                return "TextMessageWidget";
            }

            @Override // com.bytedance.android.live.room.api.panel.PanelCoverListener
            public final void LJI() {
                super.LJI();
                this.LIZJ.GB("visibility_panel_open_hide");
            }

            @Override // com.bytedance.android.live.room.api.panel.PanelCoverListener
            public final void LJII() {
                super.LJII();
                this.LIZJ.GB("visibility_panel_open_show");
            }

            @Override // X.InterfaceC1596740rXp
            public final View LIZIZ() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.LIZJ.T > 500) {
                    TextMessageWidget.Lg("getViewForAction", "Unknown visibility", false);
                    this.LIZJ.T = jCurrentTimeMillis;
                }
                return this.LIZJ.contentView;
            }

            /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
            @Override // X.InterfaceC1596740rXp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZJ(X.C1596670rXi r11) {
                /*
                    Method dump skipped, instructions count: 284
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1593930rTI.LIZJ(X.0rXi):boolean");
            }
        };
        this.V0 = false;
    }

    @Override // X.InterfaceC1589810rMe
    public final void uf1() {
        C1589660rMP c1589660rMP;
        int userCount;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (this.K != null && (c1589660rMP = this.u) != null && C1591610rPY.LIZIZ() && !InterfaceC1584170rDY.LIZ.LIZ().booleanValue()) {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
                userCount = value.getUserCount();
                if (userCount < 0) {
                    return;
                }
            } else {
                userCount = 0;
            }
            if (userCount <= c1589660rMP.LIZIZ && c1589660rMP.LIZ.LIZ() && this.K.getVisibility() == 8) {
                this.K.setVisibility(0);
                GlobalHandler.LIZIZ().postDelayed(this.U, PageSessionHandleDelay.DEFAULT);
                PluginProperty<Boolean> pluginProperty = InterfaceC1584170rDY.LIZ;
                Boolean bool = Boolean.TRUE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                if (this.z != null) {
                    MiddlewareLiveLogger.inst().sendLog("livesdk_history_comment_remind", new HashMap(), new C274780Aj3(), IRoom.class);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.0ATg, X.0rNz, X.0rO1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.0rZC, com.bytedance.android.livesdk.interactivity.publicscreen.highlight.PSHighLightContainer] */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // X.AbstractC1588580rKf, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() throws JSONException {
        int iLJJI;
        ?? r2;
        long roomId;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        TextMessageLayoutManager textMessageLayoutManager;
        ALogger.i("TextMessageWidget", "unload");
        super.onUnload();
        C1633706Lc.LIZLLL(this);
        C1590920rOR c1590920rOR = this.f6663Y;
        if (c1590920rOR != null) {
            QmiHandler.removeMessages2(c1590920rOR.LIZ, 7);
        }
        this.f6661O = false;
        this.P = false;
        LiveMessageRecyclerView liveMessageRecyclerView = this.o;
        if (liveMessageRecyclerView != null) {
            liveMessageRecyclerView.setItemAnimator(null);
            this.o.setOnCustomVisibleChangedListener(null);
            this.o.setOnHeightChangeListener(null);
        }
        C1591000rOZ c1591000rOZ = this.V;
        if (c1591000rOZ != null) {
            IMessageManager iMessageManager = (IMessageManager) c1591000rOZ.a.get("data_message_manager");
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(c1591000rOZ);
            }
            c1591000rOZ.h.clear();
            if (c1591000rOZ.g) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1591000rOZ.b, c1591000rOZ.LIZJ());
                C1590990rOY c1590990rOY = c1591000rOZ.LIZJ().s;
                ((ArrayList) c1590990rOY.f).clear();
                c1590990rOY.g.LJ();
                SelectedMsgBuffer selectedMsgBuffer = c1590990rOY.d;
                ((ArrayDeque) selectedMsgBuffer.LIZJ).clear();
                ((ArrayDeque) selectedMsgBuffer.LIZLLL).clear();
            }
            this.V = null;
        }
        this.R = false;
        this.S = false;
        this.V0 = false;
        this.n = ListScrollState.NORMAL;
        Lazy lazy = PublicScreenABHelper.LIZ;
        if (!PublicScreenABHelper.LJIIJJI(this.z) && (textMessageLayoutManager = this.q) != null) {
            textMessageLayoutManager.setStackFromEnd(false);
        }
        C1590960rOV c1590960rOV = this.v;
        RecyclerView recyclerView = c1590960rOV.a;
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(c1590960rOV);
        }
        c1590960rOV.a = null;
        c1590960rOV.b = true;
        C1590900rOP c1590900rOP = this.f6660J;
        Iterator<AbstractC1587520rIx<?>> it = c1590900rOP.LIZ.iterator();
        while (it.hasNext()) {
            DisplayTimeRecorder displayTimeRecorder = it.next().LJJIJ().LIZ;
            if (displayTimeRecorder != null) {
                displayTimeRecorder.LIZ(C1591270rP0.LIZ);
            }
        }
        c1590900rOP.LIZ.clear();
        LiveMessageRecyclerView liveMessageRecyclerView2 = c1590900rOP.LIZIZ;
        if (liveMessageRecyclerView2 != null) {
            liveMessageRecyclerView2.removeOnScrollListener(c1590900rOP.LIZJ);
            liveMessageRecyclerView2.setOnVisibilityChangedListener(null);
        }
        c1590900rOP.LIZIZ = null;
        this.N = false;
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
        IRoom iRoom = this.z;
        C1590970rOW c1590970rOW = C1591440rPH.LIZIZ;
        long j = c1590970rOW.LIZ;
        if (j > 10) {
            float f = (j - c1590970rOW.LIZJ) / j;
            long j2 = c1590970rOW.LIZIZ / j;
            if (0.0f <= f && f <= 1.0f && j2 >= 0) {
                C944720aaB c944720aaBLIZ = C1591440rPH.LIZ(iRoom, "ttlive_text_render_engine_decode_all");
                c944720aaBLIZ.LJFF(f, "success_rate");
                c944720aaBLIZ.LJI(j2, "latency");
                c944720aaBLIZ.LIZ().LIZ();
            }
        }
        long j3 = c1590970rOW.LIZLLL;
        if (j3 > 10) {
            float f2 = (j3 - c1590970rOW.LJFF) / j3;
            long j4 = c1590970rOW.LJ / j3;
            if (0.0f <= f2 && f2 <= 1.0f && j4 >= 0) {
                C944720aaB c944720aaBLIZ2 = C1591440rPH.LIZ(iRoom, "ttlive_text_render_engine_render_all");
                c944720aaBLIZ2.LJFF(f2, "success_rate");
                c944720aaBLIZ2.LJI(j4, "latency");
                c944720aaBLIZ2.LIZ().LIZ();
            }
        }
        long j5 = c1590970rOW.LIZLLL;
        if (j5 > 10) {
            C944720aaB c944720aaBLIZ3 = C1591440rPH.LIZ(iRoom, "ttlive_text_render_engine_image_error");
            c944720aaBLIZ3.LJFF(((c1590970rOW.LJI + 0) + c1590970rOW.LJII) / j5, "failed_rate");
            c944720aaBLIZ3.LJI(c1590970rOW.LJI, "image_error_count_due_to_info");
            c944720aaBLIZ3.LJI(0L, "image_error_count_due_to_load");
            c944720aaBLIZ3.LJI(c1590970rOW.LJII, "image_error_count_due_to_convert");
            c944720aaBLIZ3.LIZ().LIZ();
        }
        if (c1590970rOW.LJIIIIZZ > 10) {
            C944720aaB c944720aaBLIZ4 = C1591440rPH.LIZ(iRoom, "ttlive_text_render_engine_gift_all");
            c944720aaBLIZ4.LJI(c1590970rOW.LJIIIIZZ, "gift_giant_resource_count");
            c944720aaBLIZ4.LIZ().LIZ();
        }
        c1590970rOW.LIZ = 0L;
        c1590970rOW.LIZIZ = 0L;
        c1590970rOW.LIZJ = 0L;
        c1590970rOW.LIZLLL = 0L;
        c1590970rOW.LJ = 0L;
        c1590970rOW.LJFF = 0L;
        c1590970rOW.LJI = 0L;
        c1590970rOW.LJII = 0L;
        c1590970rOW.LJIIIIZZ = 0L;
        C1589610rMK c1589610rMK = C1589610rMK.LIZ;
        IRoom iRoom2 = this.z;
        InterfaceC1590720rO7 interfaceC1590720rO7 = this.r;
        if (interfaceC1590720rO7 == null) {
            iLJJI = 0;
        } else {
            iLJJI = interfaceC1590720rO7.LJJI();
        }
        c1589610rMK.LJIILJJIL(this, iRoom2, new C1578230r3y(iLJJI));
        UIUtils.setViewVisibility(this.contentView, 0);
        UIUtils.setViewVisibility(this.E, 0);
        this.dataCenter.removeObserver(this);
        Boolean bool = Boolean.FALSE;
        this.g = bool;
        InterfaceC1590720rO7 interfaceC1590720rO72 = this.r;
        if (interfaceC1590720rO72 != null) {
            interfaceC1590720rO72.detachView();
        }
        C267410ATg c267410ATg = this.f6665t;
        if (c267410ATg != null) {
            c267410ATg.detachView();
            this.f6665t = null;
        }
        LiveMessageRecyclerView liveMessageRecyclerView3 = this.o;
        C1588900rLB c1588900rLB = this.p;
        C1590920rOR c1590920rOR2 = this.f6663Y;
        if (liveMessageRecyclerView3 != null && c1588900rLB != null) {
            c1588900rLB.b = new ArrayList();
            if (c1590920rOR2 != null) {
                c1590920rOR2.LIZ(c1588900rLB);
            }
            r2 = 0;
            liveMessageRecyclerView3.setItemAnimator(null);
        } else {
            r2 = 0;
        }
        C267410ATg c267410ATg2 = this.f6665t;
        if (c267410ATg2 != null) {
            c267410ATg2.detachView();
            this.f6665t = r2;
        }
        C1590660rO1 c1590660rO1 = this.l;
        if (c1590660rO1 != null) {
            C1589570rMG.LIZ("onUnload");
            c1590660rO1.LIZJ(bool, true);
            QmiHandler.removeCallbacksAndMessages2(c1590660rO1.LIZIZ(), r2);
            this.l = r2;
            C1590750rOA c1590750rOA = this.f6664m;
            if (c1590750rOA != null) {
                c1590750rOA.a = r2;
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.k);
            QmiHandler.removeMessages2(this.f, 2);
            QmiHandler.removeMessages2(this.f, 5);
        }
        InterfaceC1590720rO7 interfaceC1590720rO73 = this.r;
        ?? r3 = 0;
        if (interfaceC1590720rO73 != 0) {
            interfaceC1590720rO73.LJIIZILJ(r2);
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, getRoomContext());
        if (interfaceC1583400rCJLIZ != null) {
            InterfaceC1597590rZC interfaceC1597590rZC = this.W;
            if (interfaceC1583400rCJLIZ.isAlive()) {
                interfaceC1583400rCJLIZ.oG().setValue(null);
            }
            if (interfaceC1597590rZC != null) {
                interfaceC1597590rZC.onDestroy();
            } else {
                TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
                new AObjectS39S0000000_32(23);
            }
            r3 = 0;
        }
        this.W = r3;
        PSHighLightContainer pSHighLightContainer = this.f6662X;
        if (pSHighLightContainer != null) {
            pSHighLightContainer.LJ();
            this.f6662X = r3;
        }
        RiskAdviseView riskAdviseView = this.G;
        if (riskAdviseView != null) {
            DataCenter dataCenter = this.dataCenter;
            IRoom iRoom3 = this.z;
            riskAdviseView.a.setText("");
            Disposable disposable = riskAdviseView.b;
            if (disposable != null) {
                disposable.dispose();
            }
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null) {
                if (iRoom3 != null) {
                    roomId = iRoom3.getRoomId();
                } else {
                    roomId = 0;
                }
                InterfaceC1591810rPs roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, roomId);
                if (roomDataContext != null && (interfaceC1702406epLJIIL = roomDataContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
                    value.removeMessageListener("WebcastPlatformAdviseMessage", riskAdviseView.e);
                }
            }
            UtilityKotlinExtentionsKt.LJIJI(riskAdviseView);
        }
        IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
        if (iPerformanceStrategyManager != null) {
            iPerformanceStrategyManager.unregisterPerformanceStrategyTask(210);
        }
        LiveMessageRefreshLayout liveMessageRefreshLayout = this.H;
        if (liveMessageRefreshLayout != null) {
            liveMessageRefreshLayout.setRefreshing(false);
        }
        if (this.U != null) {
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.U);
        }
        LiveMessageLoaderTip liveMessageLoaderTip = this.K;
        if (liveMessageLoaderTip != null && liveMessageLoaderTip.getVisibility() == 0) {
            this.K.setVisibility(8);
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(this.dataCenter, 0L);
        if (c07yiLIZ != null) {
            c07yiLIZ.P40(this.P0);
        }
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        this.g = bool;
    }

    @Override // X.InterfaceC1589810rMe
    public final void GB(String str) {
        C1589610rMK.LIZ.LJI(this, str);
    }

    public void onEvent(LinkInRoomAudioEvent linkInRoomAudioEvent) {
        ListScrollState listScrollState = ListScrollState.NORMAL;
        this.n = listScrollState;
        wh(listScrollState);
    }

    public void onEvent(LiveInRoomVideoChangeEvent liveInRoomVideoChangeEvent) {
        ListScrollState listScrollState = ListScrollState.NORMAL;
        this.n = listScrollState;
        wh(listScrollState);
    }

    public void onEvent(C1576860r1l c1576860r1l) {
        if (c1576860r1l.LIZ) {
            wh(ListScrollState.FOCUS);
        } else {
            wh(ListScrollState.NORMAL);
        }
    }

    @Override // X.InterfaceC1589810rMe
    public final void va(final int i) {
        final C1588900rLB c1588900rLB;
        C1590920rOR c1590920rOR = this.f6663Y;
        if (c1590920rOR != null && (c1588900rLB = this.p) != null) {
            c1590920rOR.LIZIZ(new Runnable() { // from class: X.0rOl
                public CallbackRunnable _d_p;
                public final /* synthetic */ int b = 0;

                @Override // java.lang.Runnable
                public final void run() {
                    c1588900rLB.notifyItemRangeRemoved(this.b, i);
                }
            }, "NotifyItemRangeRemoved");
        }
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        new AObjectS11S0001000_7(i, 1);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        View view = this.contentView;
        if (view != null) {
            if (i == 1 || i == 4 || i == 16 || i == 32 || i == 256) {
                view.setVisibility(8);
                Lg("EnterClear", null, false);
                GB("visibility_in_clear_screen_hide");
            }
        }
    }

    public void onEvent(C1588690rKq c1588690rKq) {
        C944170aZI.LIZJ("Receive AudioCommentPlayClickEvent mAudioPresenter NULL");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        View view = this.contentView;
        if (view != null) {
            if (i == 1 || i == 4 || i == 16 || i == 32 || i == 256) {
                view.setVisibility(0);
                Lg("ExitClear", null, true);
                GB("visibility_in_clear_screen_show");
            }
        }
    }

    @Override // X.InterfaceC1589810rMe
    public final void E61(int i) {
        vh(this.w + i);
        if (this.w >= 300) {
            this.n = ListScrollState.NORMAL;
            vh(0);
            this.q.LJIILLIIL(1.0f);
            if (b1) {
                this.o.scrollToPosition(this.p.getItemCount() - 1);
            } else {
                this.o.smoothScrollToPosition(this.p.getItemCount() - 1);
            }
            this.x = this.p.getItemCount() - 1;
        }
    }

    @Override // X.InterfaceC1589810rMe
    public final void Qe1(IMessage iMessage) {
        if (Jg().LIZLLL && (iMessage instanceof IOfficialChannelForAnchorMessage)) {
            IOfficialChannelForAnchorMessage iOfficialChannelForAnchorMessage = (IOfficialChannelForAnchorMessage) iMessage;
            long endTimeStamp = (iOfficialChannelForAnchorMessage.getEndTimeStamp() - (LiveNtpUtil.currentTimeMillis() / 1000)) - 60;
            if (endTimeStamp <= 0) {
                return;
            }
            ((InterfaceC918970Zue) Observable.timer(endTimeStamp, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZJ(new AConsumerS283S0200000_32(this, iOfficialChannelForAnchorMessage, 8), new AConsumerS189S0000000_32(8));
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message == null) {
            return;
        }
        int i = message.what;
        if (5 == i) {
            if (this.r != null) {
                C1589570rMG.LIZ("remove room notice from message list");
                this.r.LJJJJJL();
                return;
            }
            return;
        }
        if (i != 7) {
            return;
        }
        if (this.Z && this.L0 < this.H0 && this.o.isComputingLayout()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = message.what;
            messageObtain.obj = message.obj;
            this.f.sendMessage(messageObtain);
            this.L0++;
            return;
        }
        if (!(message.obj instanceof Runnable)) {
            return;
        }
        if (this.L0 != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("public screen update error, try update loop times:");
            sb.append(this.L0);
            SafetyGuard.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        ((Runnable) message.obj).run();
        this.L0 = 0;
    }

    public final void wh(ListScrollState listScrollState) {
        InterfaceC1702406ep<InterfaceC1587000rI7> interfaceC1702406epC61;
        InterfaceC1587000rI7 value;
        if (this.n == listScrollState) {
            return;
        }
        ListScrollState listScrollState2 = ListScrollState.NORMAL;
        boolean z = false;
        if (listScrollState == listScrollState2) {
            boolean z2 = C1587820rJR.LIZ;
            InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
            if (interfaceC1583400rCJLJ != null && (interfaceC1702406epC61 = interfaceC1583400rCJLJ.c61()) != null && (value = interfaceC1702406epC61.getValue()) != null && value.isDialogShowing()) {
                return;
            }
        }
        this.n = listScrollState;
        if (listScrollState2 == listScrollState) {
            vh(0);
            this.q.LJIILLIIL(1.0f);
            if (b1) {
                this.o.scrollToPosition(this.p.getItemCount() - 1);
            } else {
                this.o.smoothScrollToPosition(this.p.getItemCount() - 1);
            }
            this.x = this.p.getItemCount() - 1;
        }
        C1590960rOV c1590960rOV = this.v;
        if (this.n == listScrollState2) {
            z = true;
        }
        c1590960rOV.b = z;
        c1590960rOV.LLJJIJIL();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if ((!r0) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vh(int r13) {
        /*
            r12 = this;
            boolean r0 = r12.isViewValid()
            if (r0 != 0) goto L7
            return
        L7:
            com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget$ListScrollState r1 = com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget.ListScrollState.NORMAL
            com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget$ListScrollState r0 = r12.n
            r2 = 0
            if (r1 == r0) goto L4e
            if (r13 <= 0) goto L4e
            boolean r0 = r12.M
            r4 = 1
            if (r0 == 0) goto L38
            boolean r0 = r12.P
            if (r0 != 0) goto L59
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.TextMessageLayoutManager r0 = r12.q
            int r5 = r0.getItemCount()
            r3 = 0
            r1 = 0
        L21:
            if (r3 >= r5) goto L3f
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.TextMessageLayoutManager r0 = r12.q
            android.view.View r0 = r0.findViewByPosition(r3)
            if (r0 == 0) goto L35
            int r0 = r0.getHeight()
            int r1 = r1 + r0
            X.0oIm r0 = r12.s
            int r0 = r0.a
            int r1 = r1 + r0
        L35:
            int r3 = r3 + 1
            goto L21
        L38:
            com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView r0 = r12.o
            boolean r0 = r0.canScrollVertically(r4)
            goto L4a
        L3f:
            com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView r0 = r12.o
            int r0 = r0.getHeight()
            if (r1 < r0) goto L57
            r0 = 1
        L48:
            r12.P = r0
        L4a:
            r0 = r0 ^ 1
            if (r0 == 0) goto L59
        L4e:
            android.view.View r1 = r12.h
            r0 = 4
            r1.setVisibility(r0)
            r12.w = r2
            return
        L57:
            r0 = 0
            goto L48
        L59:
            r12.w = r13
            r0 = 100
            if (r13 >= r0) goto Lac
            java.lang.String r6 = java.lang.String.valueOf(r13)
        L63:
            android.widget.TextView r5 = r12.j
            android.content.Context r0 = r12.context
            android.content.res.Resources r3 = r0.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r1[r2] = r6
            r0 = 2131858269(0x7f11935d, float:1.9350321E38)
            java.lang.String r0 = r3.getString(r0, r1)
            r5.setText(r0)
            android.view.View r0 = r12.h
            int r0 = r0.getVisibility()
            if (r0 == 0) goto La6
            android.content.Context r0 = r12.context
            com.bytedance.android.livesdk.log.MobLogger r3 = com.bytedance.android.livesdk.log.MobLogger.with(r0)
            java.lang.String r1 = "audience_live_message_new_notice"
            java.lang.String r0 = "show"
            r3.send(r1, r0)
            android.view.animation.TranslateAnimation r3 = new android.view.animation.TranslateAnimation
            r4 = 1
            r5 = 0
            r9 = 1065353216(0x3f800000, float:1.0)
            r6 = r4
            r7 = r5
            r8 = r4
            r10 = r4
            r11 = r5
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = 100
            r3.setDuration(r0)
            android.view.View r0 = r12.h
            r0.startAnimation(r3)
        La6:
            android.view.View r0 = r12.h
            r0.setVisibility(r2)
            return
        Lac:
            java.lang.String r6 = "99+"
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget.vh(int):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object... objArr) {
        C1588900rLB c1588900rLB;
        InterfaceC834780Wi9 publicScreenTouchInterceptorCache;
        LiveMessageRecyclerView liveMessageRecyclerView = (LiveMessageRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.qtg);
        this.o = liveMessageRecyclerView;
        this.f6663Y = new C1590920rOR(this.f, liveMessageRecyclerView);
        if (!C1581580r9N.LIZ.getValue().booleanValue()) {
            this.o.setHorizontalFadingEdgeEnabled(false);
            this.o.setVerticalFadingEdgeEnabled(false);
        }
        this.H = (LiveMessageRefreshLayout) findViewById(R.id.o8w);
        this.K = (LiveMessageLoaderTip) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.pwo);
        this.L = (ViewGroup) findViewById(R.id.ob6);
        this.I = new C1659406Uz(getContext(), this.L);
        this.H.setRefreshing(false);
        this.H.setHeaderController(new C1591230rOw(this));
        this.H.setOnRefreshListener(new C1EUQ() { // from class: X.0rOq
            @Override // X.C1EUQ
            public final void onRefresh() {
                this.LIZ.H.setRefreshing(false);
            }
        });
        LiveMessageRefreshLayout liveMessageRefreshLayout = this.H;
        C1659406Uz c1659406Uz = this.I;
        if (c1659406Uz == null) {
            liveMessageRefreshLayout.getClass();
        } else {
            liveMessageRefreshLayout.q = c1659406Uz;
            liveMessageRefreshLayout.addView(c1659406Uz);
        }
        this.o.setCanScrollUp(true);
        if (LiveInfraSettingKeys.LIVE_ON_MEASURE_OPT_CONFIG.getValue().getPublicMessagesOnMeasureOpt()) {
            this.o.setHasFixedSize(true);
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LJIIJ("ttlive_comment", "public comment measure opt enabled");
        }
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.qtd);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.qte);
        this.i = (PublicScreenTopLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0cg_res_0x7f0aabc7);
        this.k = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.qtf);
        PublicScreenContext publicScreenContext = this.a;
        if (publicScreenContext != null) {
            c1588900rLB = new C1588740rKv(publicScreenContext, this);
        } else {
            c1588900rLB = new C1588900rLB(this);
        }
        this.p = c1588900rLB;
        if (C1590770rOC.LIZ.getValue().LIZIZ()) {
            this.p.c = new InterfaceC1589440rM3() { // from class: X.0rO9
                @Override // X.InterfaceC1589440rM3
                public final void preload() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hasPullDown = ");
                    sb.append(this.LIZ.N);
                    ALogger.i("HistoryMessageDebug", StringBuilderCache.release(sb));
                    TextMessageWidget textMessageWidget = this.LIZ;
                    if (textMessageWidget.r != null && textMessageWidget.N) {
                        ALogger.i("HistoryMessageDebug", "用户手动下拉触发预加载");
                        this.LIZ.r.loadMore();
                    }
                }
            };
        }
        TextMessageLayoutManager textMessageLayoutManager = new TextMessageLayoutManager(this.context);
        this.q = textMessageLayoutManager;
        textMessageLayoutManager.LJIILLIIL(1.0f);
        this.q.setMeasurementCacheEnabled(true);
        this.o.setLayoutManager(this.q);
        C1472090oIm c1472090oIm = new C1472090oIm(1, C1592520rR1.LJ(C079C.LIZ(this.dataCenter, false), isScreenPortrait()), false);
        this.s = c1472090oIm;
        this.o.addItemDecoration(c1472090oIm);
        this.o.setAccessibilityDelegateCompat(new C1591180rOr(this.o));
        C1590750rOA c1590750rOA = new C1590750rOA();
        this.f6664m = c1590750rOA;
        this.o.addItemDecoration(c1590750rOA);
        LiveMessageRecyclerView liveMessageRecyclerView2 = this.o;
        final C1590820rOH c1590820rOH = new C1590820rOH(this);
        liveMessageRecyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(c1590820rOH) { // from class: X.0rOB
            public final InterfaceC1590830rOI a;

            {
                Intrinsics.checkNotNullParameter(c1590820rOH, "removedMsgHandler");
                this.a = c1590820rOH;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
                View childAt;
                InterfaceC1590650rO0 interfaceC1590650rO0;
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.onDrawOver(c, parent, state);
                if (parent.getChildCount() <= 0 || (childAt = parent.getChildAt(parent.getChildCount() - 1)) == null) {
                    return;
                }
                Object tag = childAt.getTag(R.id._1ci_res_0x7f0ab226);
                if (tag instanceof InterfaceC1590650rO0) {
                    interfaceC1590650rO0 = (InterfaceC1590650rO0) tag;
                } else {
                    interfaceC1590650rO0 = null;
                }
                if (interfaceC1590650rO0 instanceof C1588950rLG) {
                    InterfaceC1590830rOI interfaceC1590830rOI = this.a;
                    long j = ((C1588950rLG) interfaceC1590650rO0).LIZ;
                    TextMessageWidget textMessageWidget = ((C1590820rOH) interfaceC1590830rOI).LIZ;
                    if (!QmiHandler.hasMessages2(textMessageWidget.f, 5)) {
                        textMessageWidget.f.sendEmptyMessageDelayed(5, j);
                    }
                }
            }
        });
        this.o.setAdapter(this.p);
        this.o.setItemAnimator(null);
        this.o.addOnScrollListener(new ASListenerS21S0100000_32(this, 5));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.o, new View.OnTouchListener() { // from class: X.0rOQ
            public double a;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1) {
                    if (!this.b.o.canScrollVertically(1)) {
                        this.b.wh(TextMessageWidget.ListScrollState.NORMAL);
                    } else {
                        this.b.wh(TextMessageWidget.ListScrollState.FOCUS);
                        int iFindLastVisibleItemPosition = this.b.q.findLastVisibleItemPosition();
                        TextMessageWidget textMessageWidget = this.b;
                        int i = textMessageWidget.x;
                        if (iFindLastVisibleItemPosition > i) {
                            textMessageWidget.vh(textMessageWidget.w - (iFindLastVisibleItemPosition - i));
                            this.b.x = iFindLastVisibleItemPosition;
                        }
                    }
                    if (this.b.B) {
                        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                        C274780Aj3 c274780Aj3 = new C274780Aj3();
                        c274780Aj3.LIZIZ = "live_detail";
                        middlewareLiveLoggerInst.sendLog("livesdk_comment_slide_up", c274780Aj3, IRoom.class);
                    }
                    this.b.B = false;
                } else {
                    if (motionEvent.getAction() == 3) {
                        this.b.B = false;
                        return false;
                    }
                    if (motionEvent.getAction() == 0) {
                        this.a = motionEvent.getRawY();
                        return false;
                    }
                    if (motionEvent.getAction() == 2 && motionEvent.getRawY() - this.a > 10.0d) {
                        TextMessageWidget textMessageWidget2 = this.b;
                        if (textMessageWidget2.S) {
                            TextMessageWidget.ListScrollState listScrollState = textMessageWidget2.n;
                            TextMessageWidget.ListScrollState listScrollState2 = TextMessageWidget.ListScrollState.FOCUS;
                            if (listScrollState != listScrollState2) {
                                textMessageWidget2.wh(listScrollState2);
                                int iFindLastVisibleItemPosition2 = this.b.q.findLastVisibleItemPosition();
                                TextMessageWidget textMessageWidget3 = this.b;
                                int i2 = textMessageWidget3.x;
                                if (iFindLastVisibleItemPosition2 > i2) {
                                    textMessageWidget3.vh(textMessageWidget3.w - (iFindLastVisibleItemPosition2 - i2));
                                    this.b.x = iFindLastVisibleItemPosition2;
                                    return false;
                                }
                            }
                        }
                    }
                }
                return false;
            }
        });
        this.o.setOnFlingListener(new RecyclerView.OnFlingListener() { // from class: X.0rOU
            @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
            public final boolean onFling(int i, int i2) {
                if (i2 == 0) {
                    if (!this.LIZ.o.canScrollVertically(1)) {
                        this.LIZ.wh(TextMessageWidget.ListScrollState.NORMAL);
                        return false;
                    }
                    this.LIZ.wh(TextMessageWidget.ListScrollState.FOCUS);
                    int iFindLastVisibleItemPosition = this.LIZ.q.findLastVisibleItemPosition();
                    TextMessageWidget textMessageWidget = this.LIZ;
                    int i3 = textMessageWidget.x;
                    if (iFindLastVisibleItemPosition <= i3) {
                        return false;
                    }
                    textMessageWidget.vh(textMessageWidget.w - (iFindLastVisibleItemPosition - i3));
                    this.LIZ.x = iFindLastVisibleItemPosition;
                    return false;
                }
                return false;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS69S0100000_32(this, 19));
        TextView textView = this.j;
        if (textView != null) {
            C1606980roL c1606980roL = new C1606980roL(textView);
            c1606980roL.f = Button.class.getName();
            ViewCompat.setAccessibilityDelegate(textView, c1606980roL);
        }
        if (LiveConfigSettingKeysCollection$LIVE_PUBLIC_SCREEN_INTERCEPTOR_VIEW.INSTANCE.getValue().booleanValue()) {
            ViewGroup viewGroup = this.containerView;
            if ((viewGroup instanceof PublicScreenTextMessageFrameLayout) && (publicScreenTouchInterceptorCache = ((PublicScreenTextMessageFrameLayout) viewGroup).getPublicScreenTouchInterceptorCache()) != null) {
                ((PublicScreenTextMessageFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o8x)).setPublicScreenTouchInterceptor(publicScreenTouchInterceptorCache);
            }
        }
    }

    @Override // X.AbstractC1588580rKf, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object... objArr) {
        DataCenter dataCenter;
        TextMessageLayoutManager textMessageLayoutManager;
        ALogger.i("TextMessageWidget", "loaded");
        super.onLoad(objArr);
        C1633706Lc.LIZJ(this);
        IRoom iRoom = (IRoom) this.dataCenter.get("data_room");
        this.z = iRoom;
        this.y = 0L;
        if (PublicScreenABHelper.LJIIJJI(iRoom) && (textMessageLayoutManager = this.q) != null) {
            try {
                textMessageLayoutManager.setStackFromEnd(true);
                this.v.LLJJIJIL();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.w.tex52", "olo", "java/lang/IllegalStateException", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "RecyclerView stackFromEnd Exception");
            }
        }
        registerRxBus(LinkInRoomAudioEvent.class, new AConsumerS119S0100000_32(this, 392));
        registerRxBus(LiveInRoomVideoChangeEvent.class, new AConsumerS119S0100000_32(this, 393));
        registerRxBus(C1483580obJ.class, new AConsumerS119S0100000_32(this, 394));
        registerRxBus(C1588690rKq.class, new AConsumerS119S0100000_32(this, 395));
        registerRxBus(C1529005rx.class, new AConsumerS119S0100000_32(this, 396));
        registerRxBus(C1576860r1l.class, new AConsumerS119S0100000_32(this, 397));
        registerRxBus(ClearScreenEvent.class, new AConsumerS119S0100000_32(this, 398));
        registerRxBus(FullDialogHoverEvent.class, new AConsumerS119S0100000_32(this, 399));
        registerRxBus(C1549205vD.class, new AConsumerS119S0100000_32(this, 400));
        DataCenter dataCenter2 = this.dataCenter;
        dataCenter2.observeForever("data_normal_gift_end_event", this);
        dataCenter2.observeForever("cmd_hide_in_douyin_commerce", this);
        dataCenter2.observe("data_media_introduction_showing", this);
        dataCenter2.observe("data_pre_show_keyboard", this);
        dataCenter2.observe("data_keyboard_status_douyin", this);
        dataCenter2.observe("data_keyboard_status", this);
        dataCenter2.observe("cmd_widget_loaded", this);
        dataCenter2.observeForever("cmd_show_dynamic_emoji_in_comment", this);
        dataCenter2.observe("cmd_scroll_public_screen_msg_to_last", this);
        dataCenter2.observe("data_room_comment_status", this);
        dataCenter2.observe("DATA_PUBLIC_SCREEN_OVERLAPPING_HEIGHT", this);
        C07YI c07yiLIZ = C1460470o02.LIZ(this.dataCenter, 0L);
        if (c07yiLIZ != null && isScreenPortrait()) {
            c07yiLIZ.Lx0(this.P0);
        }
        C1GQ6 c1gq6 = new C1GQ6() { // from class: X.0rO6
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:109:0x0327  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x028d  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 872
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1590710rO6.run():void");
            }

            {
                super("live_text_message_widget_load");
            }
        };
        if (C1539405td.LIZ.getValue().booleanValue()) {
            UIUtils.setViewVisibility(this.contentView, 0);
        } else if (getRoomContextService() != null && getRoomContextService().getRoomDataContext(this.dataCenter, 0L).Lb() != null) {
            getRoomContextService().getRoomDataContext(this.dataCenter, 0L).Lb().LIZ(new AObjectS199S0200000_32(this, c1gq6, 9));
        }
        if (new SettingKey<Boolean>() { // from class: X.081w
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            BasePerformanceStrategyTask basePerformanceStrategyTask = new BasePerformanceStrategyTask() { // from class: X.0rPM
                @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                public final boolean onTriggerEnhance(int i, Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor) {
                    return false;
                }

                @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                public final void onTriggerOrigin(Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor) {
                    HashMap map2 = new HashMap();
                    map2.put(Scene.SCENE_SERVICE, "public_screen");
                    iPerformanceStrategyMonitor.updatePerformanceNotifyMonitor(map2, 0);
                    TextMessageWidget.b1 = false;
                    iPerformanceStrategyMonitor.updatePerformanceExecuteMonitor(map2, 0);
                }

                @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                public final boolean onTriggerDegrade(int i, Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor) {
                    HashMap map2 = new HashMap();
                    map2.put(Scene.SCENE_SERVICE, "public_screen");
                    iPerformanceStrategyMonitor.updatePerformanceNotifyMonitor(map2, i);
                    TextMessageWidget.b1 = true;
                    iPerformanceStrategyMonitor.updatePerformanceExecuteMonitor(map2, i);
                    return false;
                }
            };
            IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
            if (iPerformanceStrategyManager != null) {
                iPerformanceStrategyManager.registerPerformanceStrategyTask(210, basePerformanceStrategyTask);
            }
        }
        C1591370rPA.LIZ(PSRoomStatDescNode.PublicScreenShowStatus, "no_message");
        if (C1869107Dq.LIZ().LIZ) {
            HashMap map = new HashMap();
            map.put("screen_height", C1592660rRF.LIZIZ(C1592680rRH.LIZIZ.LIZIZ()));
            map.put("font_size", C1592660rRF.LIZ(C1592700rRJ.LIZIZ.LIZIZ()));
            String str = InterfaceC1584170rDY.LIZIZ.LIZ().get("public_screen_operate_freq");
            if (str == null) {
                str = "0";
            }
            map.put("screen_consume_layer", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_common_screen_launch", map, IRoom.class, C274780Aj3.class);
        }
        PublicScreenTopLayout publicScreenTopLayout = this.i;
        if (publicScreenTopLayout != null && (dataCenter = this.dataCenter) != null) {
            publicScreenTopLayout.setTopMarginWhenShowing(((Integer) dataCenter.get("DATA_PUBLIC_SCREEN_OVERLAPPING_HEIGHT", (String) 0)).intValue());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget.onChanged(java.lang.Object):void");
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        RxBus.LIZJ().LIZIZ(cls).compose(getAutoUnbindTransformer()).subscribe((Consumer<? super R>) consumer);
    }

    @Override // X.InterfaceC1589810rMe
    public final void VL0(int i, long j) {
        Jg().LJIILIIL = i;
        Jg().LJIILJJIL = j;
        C1364340lUz c1364340lUz = this.Q;
        if (c1364340lUz != null) {
            float fLJIJJLI = (i * 1.0f) / C1621630sBy.LJIJJLI();
            if (fLJIJJLI < 0.0f) {
                ALogger.e("BaseScrollItemAnimator", "scroll speed has negative value!!!");
            } else {
                c1364340lUz.LIZ = fLJIJJLI;
            }
            C1364340lUz c1364340lUz2 = this.Q;
            if (j < 0) {
                c1364340lUz2.getClass();
                ALogger.e("BaseScrollItemAnimator", "max duration has negative value!!!");
            } else {
                c1364340lUz2.LIZJ = j;
            }
        }
    }

    @Override // X.InterfaceC1589810rMe
    public final void mP0(int i, long j) {
        C1588900rLB c1588900rLB;
        this.q.LJIILLIIL(Jg().LJIILIIL);
        C1590920rOR c1590920rOR = this.f6663Y;
        if (c1590920rOR != null && (c1588900rLB = this.p) != null) {
            c1590920rOR.LIZIZ(new RunnableC1590690rO4(c1588900rLB, i), "NotifyItemChanged");
        }
        uh(0, 0, j);
    }

    @Override // X.InterfaceC1589810rMe
    public final void th1(final int i, boolean z) {
        C1590920rOR c1590920rOR;
        final C1588900rLB c1588900rLB;
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        new AObjectS11S0001000_7(i, 0);
        C1590920rOR c1590920rOR2 = this.f6663Y;
        if (c1590920rOR2 != null && (c1588900rLB = this.p) != null) {
            c1590920rOR2.LIZIZ(new Runnable() { // from class: X.0rOm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1588900rLB.notifyItemRemoved(i);
                }
            }, "NotifyItemRemoved");
        }
        if (i != this.p.getItemCount() && (c1590920rOR = this.f6663Y) != null) {
            final C1588900rLB c1588900rLB2 = this.p;
            final int itemCount = c1588900rLB2.getItemCount() - i;
            c1590920rOR.LIZIZ(new Runnable() { // from class: X.0rOj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1588900rLB2.notifyItemRangeChanged(i, itemCount);
                }
            }, "NotifyItemRangeChanged");
        }
        if (z) {
            Kg();
        }
    }

    public static void Lg(String str, String str2, boolean z) {
        PublicScreenTraceMonitor.LJII("TextMessageWidget", str, str2, z);
    }

    @Override // X.InterfaceC1589810rMe
    public final void dP(final int i, final int i2, long j) {
        final C1588900rLB c1588900rLB;
        this.q.LJIILLIIL(Jg().LJIILIIL);
        C1590920rOR c1590920rOR = this.f6663Y;
        if (c1590920rOR != null && (c1588900rLB = this.p) != null) {
            c1590920rOR.LIZIZ(new Runnable() { // from class: X.0rOk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1588900rLB.notifyItemRangeInserted(i, i2);
                }
            }, "ItemRangeInsert");
        }
        uh(i, i2, j);
    }

    public final void uh(int i, int i2, long j) {
        boolean z;
        if (ListScrollState.NORMAL == this.n || this.A) {
            this.A = true;
            int itemCount = this.p.getItemCount() - 1;
            this.x = itemCount;
            if (this.R) {
                if (i + i2 >= this.p.getItemCount()) {
                    z = true;
                } else {
                    z = false;
                }
                if ((j > 0 && j == this.y) || z || this.o.canScrollVertically(1)) {
                    this.o.scrollToPosition(this.x);
                    this.y = j;
                    return;
                }
                return;
            }
            if (b1) {
                this.o.scrollToPosition(itemCount);
            } else {
                this.o.smoothScrollToPosition(itemCount);
            }
        }
    }
}
