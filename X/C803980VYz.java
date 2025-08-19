package X;

import android.content.Context;
import android.util.Pair;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.IBDAccount;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803980VYz {
    public static final C803980VYz LIZ = new C803980VYz();
    public static boolean LIZIZ;

    public static void LIZ() {
        try {
            TTAccountInit.LIZJ(new AbstractC802520VTj() { // from class: X.0VTi
                @Override // com.ss.android.TTAccountConfig
                public final boolean LIZLLL() {
                    return true;
                }

                @Override // com.ss.android.TTAccountConfig
                public final void LJ() {
                }

                @Override // com.ss.android.TTAccountConfig
                public final String host() {
                    return "aweme.snssdk.com";
                }

                @Override // com.ss.android.TTAccountConfig
                public final void isLocalTest() {
                }

                @Override // com.ss.android.TTAccountConfig
                public final InterfaceC802560VTn LIZJ() {
                    return new InterfaceC802560VTn() { // from class: X.0VTk
                        @Override // X.InterfaceC802560VTn
                        public final void init() {
                        }
                    };
                }

                @Override // com.ss.android.TTAccountConfig
                public final InterfaceC803840VYl getLogger() {
                    return new InterfaceC803840VYl() { // from class: X.08EG
                        @Override // X.InterfaceC803840VYl
                        public final void d(String tag, String msg) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            CrashlyticsWrapper.log(3, tag, msg);
                        }

                        @Override // X.InterfaceC803840VYl
                        public final void i(String tag, String msg) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            CrashlyticsWrapper.log(4, tag, msg);
                        }

                        @Override // X.InterfaceC803840VYl
                        public final void v(String tag, String msg) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            CrashlyticsWrapper.log(2, tag, msg);
                        }

                        @Override // X.InterfaceC803840VYl
                        public final void e(String tag, String msg, Throwable th) {
                            String strRelease;
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(msg);
                            if (th != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append('\n');
                                sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
                                strRelease = StringBuilderCache.release(sb2);
                            } else {
                                strRelease = "";
                            }
                            sb.append(strRelease);
                            CrashlyticsWrapper.log(6, tag, StringBuilderCache.release(sb));
                        }

                        @Override // X.InterfaceC803840VYl
                        public final void w(String tag, String msg, Throwable th) {
                            String strRelease;
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(msg);
                            if (th != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append('\n');
                                sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
                                strRelease = StringBuilderCache.release(sb2);
                            } else {
                                strRelease = "";
                            }
                            sb.append(strRelease);
                            CrashlyticsWrapper.log(5, tag, StringBuilderCache.release(sb));
                        }
                    };
                }

                @Override // com.ss.android.TTAccountConfig
                public final InterfaceC803320VWl LIZIZ() {
                    return new AbstractC802490VTg() { // from class: X.0VTh
                        @Override // X.InterfaceC803320VWl
                        public final void LIZIZ() {
                        }
                    };
                }

                @Override // com.ss.android.TTAccountConfig
                public final Context getApplicationContext() {
                    return AppContextManager.INSTANCE.getApplicationContext();
                }
            }, null, null);
            IBDAccount iBDAccountInstance = BDAccountDelegate.instance(AppContextManager.INSTANCE.getApplicationContext());
            Lazy lazy = WidgetProcessSPHelper.LIZ;
            iBDAccountInstance.LJII(WidgetProcessSPHelper.LIZ(WidgetProcessSPHelper.State.LOGIN_STATE));
            ArrayList arrayList = new ArrayList();
            arrayList.add("snssdk.com");
            TTTokenManager.LIZ(arrayList);
            try {
                iBDAccountInstance.LJIIIIZZ();
                C0VY8 c0vy8 = new C0VY8();
                c0vy8.LIZ = 60000L;
                c0vy8.LIZIZ = new InterfaceC804230VZy() { // from class: X.0Vbe
                    @Override // X.InterfaceC804230VZy
                    public final Pair<String, String> LIZ(IBDXBridgeContext bridgeContext) {
                        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                        List<String> list = SecurityContextUtils.LIZ;
                        return new Pair<>("x-security-argus", SecurityContextUtils.LIZLLL(bridgeContext));
                    }
                };
                TTAccountInit.LIZJ = c0vy8;
            } catch (Exception e) {
                WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
                String strValueOf = String.valueOf(e.getMessage());
                widgetProcessUtil.getClass();
                WidgetProcessUtil.LJIIIIZZ("AccountInitHelper", strValueOf);
            }
            C0VZB c0vzb = new C0VZB();
            c0vzb.LJI = 60000L;
            c0vzb.LIZIZ(arrayList);
            TTTokenManager.LJI(AppContextManager.INSTANCE.getApplicationContext(), c0vzb);
            LIZIZ = true;
        } catch (Exception e2) {
            WidgetProcessUtil widgetProcessUtil2 = WidgetProcessUtil.INSTANCE;
            String strValueOf2 = String.valueOf(e2.getMessage());
            widgetProcessUtil2.getClass();
            WidgetProcessUtil.LJIIIIZZ("AccountInitHelper", strValueOf2);
        }
    }
}
