package X;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.ies.bullet.core.container.IActionModeProvider;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ptG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533150ptG {
    public String LIZ = "";
    public final TransmitHandler LIZIZ;

    public C1533150ptG() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SSWebView$ActionModeHelper_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            MonitorCenter.LIZJ.onEvent(this.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_press"), TuplesKt.to("event_source", "event_source_press_text_panel")), null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ptJ] */
    public final ActionMode.Callback LIZ(final ActionMode.Callback callback, final SSWebView webView, final IActionModeProvider iActionModeProvider, boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (z) {
            return new ActionMode.Callback() { // from class: X.0ptH
                @Override // android.view.ActionMode.Callback
                public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                    return false;
                }

                @Override // android.view.ActionMode.Callback
                public final void onDestroyActionMode(ActionMode actionMode) {
                }

                @Override // android.view.ActionMode.Callback
                public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                    return false;
                }

                @Override // android.view.ActionMode.Callback
                public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                    if (actionMode != null) {
                        actionMode.setTitle((CharSequence) null);
                        actionMode.setSubtitle((CharSequence) null);
                        actionMode.getMenu().clear();
                        return true;
                    }
                    return true;
                }
            };
        }
        if (callback == null) {
            return null;
        }
        final ?? r1 = new InterfaceC1533230ptO() { // from class: X.0ptJ
            @Override // X.InterfaceC1533230ptO
            public final void onDestroyActionMode(ActionMode actionMode) {
                callback.onDestroyActionMode(actionMode);
            }

            @Override // X.InterfaceC1533230ptO
            public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                return callback.onActionItemClicked(actionMode, menuItem);
            }

            @Override // X.InterfaceC1533230ptO
            public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                return callback.onCreateActionMode(actionMode, menu);
            }

            @Override // X.InterfaceC1533230ptO
            public final boolean onPrepareActionMode(final ActionMode actionMode, Menu menu) {
                IActionModeProvider iActionModeProvider2;
                List<C964960b6p> listProvideSelectMenuItemList;
                MenuItem menuItemAdd;
                boolean zOnPrepareActionMode = callback.onPrepareActionMode(actionMode, menu);
                if (z2 && menu != null && (iActionModeProvider2 = iActionModeProvider) != null && (listProvideSelectMenuItemList = iActionModeProvider2.provideSelectMenuItemList(menu)) != null && !listProvideSelectMenuItemList.isEmpty() && actionMode != null) {
                    final C1533150ptG c1533150ptG = this;
                    final SSWebView sSWebView = webView;
                    c1533150ptG.getClass();
                    MonitorCenter.LIZJ.onEvent(c1533150ptG.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_ui"), TuplesKt.to("event_source", "event_source_press_text_panel")), null);
                    Menu menu2 = actionMode.getMenu();
                    if (menu2 != null) {
                        menu2.clear();
                    }
                    for (final C964960b6p c964960b6p : listProvideSelectMenuItemList) {
                        Menu menu3 = actionMode.getMenu();
                        if (menu3 != null && (menuItemAdd = menu3.add(c964960b6p.LIZ)) != null) {
                            menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: X.0ptK
                                @Override // android.view.MenuItem.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    SSWebView sSWebView2 = sSWebView;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("javascript:");
                                    sb.append("(function getSelectedText() {return window.getSelection().toString();})()");
                                    String strRelease = StringBuilderCache.release(sb);
                                    final C1533150ptG c1533150ptG2 = c1533150ptG;
                                    final ActionMode actionMode2 = actionMode;
                                    final C964960b6p c964960b6p2 = c964960b6p;
                                    sSWebView2.evaluateJavascript(strRelease, new ValueCallback() { // from class: X.0ptL
                                        @Override // android.webkit.ValueCallback
                                        public final void onReceiveValue(Object obj) {
                                            final String str = (String) obj;
                                            TransmitHandler transmitHandler = c1533150ptG2.LIZIZ;
                                            final ActionMode actionMode3 = actionMode2;
                                            final C964960b6p c964960b6p3 = c964960b6p2;
                                            transmitHandler.post(new Runnable() { // from class: X.0ptM
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    actionMode3.finish();
                                                    Function1<String, Unit> function1 = c964960b6p3.LIZIZ;
                                                    String text = str;
                                                    Intrinsics.checkNotNullExpressionValue(text, "text");
                                                    function1.invoke(StringsKt__StringsKt.removeSurrounding(text, (CharSequence) "\""));
                                                }
                                            });
                                        }
                                    });
                                    return true;
                                }
                            });
                        }
                    }
                }
                return zOnPrepareActionMode;
            }

            @Override // X.InterfaceC1533230ptO
            public final boolean LIZ(ActionMode actionMode, View view, Rect rect) {
                ActionMode.Callback callback2 = callback;
                if (callback2 instanceof ActionMode.Callback2) {
                    ((ActionMode.Callback2) callback2).onGetContentRect(actionMode, view, rect);
                    return true;
                }
                return false;
            }
        };
        return new ActionMode.Callback2() { // from class: X.0ptN
            @Override // android.view.ActionMode.Callback
            public final void onDestroyActionMode(ActionMode actionMode) {
                r1.onDestroyActionMode(actionMode);
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                return r1.onActionItemClicked(actionMode, menuItem);
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                return r1.onCreateActionMode(actionMode, menu);
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return r1.onPrepareActionMode(actionMode, menu);
            }

            @Override // android.view.ActionMode.Callback2
            public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
                if (!r1.LIZ(actionMode, view, rect)) {
                    super.onGetContentRect(actionMode, view, rect);
                }
            }
        };
    }
}
