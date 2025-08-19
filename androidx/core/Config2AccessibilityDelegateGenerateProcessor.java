package androidx.core;

import X.C563140Lw5;
import X.C563160Lw7;
import X.C563170Lw8;
import X.C563180Lw9;
import X.C563190LwA;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig;
import com.bytedance.android.accessibilityLib_Core.config.bean.AccessibilitySupportType;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.ClassType;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.ConfigType;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.EventTextType;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.EventType;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.SelectMode;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes6.dex */
public final class Config2AccessibilityDelegateGenerateProcessor {
    public static final String[] LIZIZ = {"icon", "o5p"};
    public C563170Lw8 LIZ;

    public final class AccessibilityDelegateComposite extends AccessibilityDelegateCompat {
        public IBaseConfig a;
        public final /* synthetic */ Config2AccessibilityDelegateGenerateProcessor b;

        public final void LJI(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            IBaseConfig iBaseConfig = this.a;
            Intrinsics.checkNotNullParameter(iBaseConfig, "<this>");
            ClassType classType = iBaseConfig.LIZIZ().LJIILLIIL;
            if (classType != ClassType.Default) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set class type = ");
                sb.append(classType);
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                if (accessibilityNodeInfoCompat != null) {
                    accessibilityNodeInfoCompat.setClassName(classType.getClassName().getValue());
                }
            }
        }

        public final void LJII(View view) {
            if (view == null) {
                return;
            }
            IBaseConfig iBaseConfig = this.a;
            Intrinsics.checkNotNullParameter(iBaseConfig, "<this>");
            if (iBaseConfig.LIZIZ().LJIIL == ConfigType.Dialog) {
                AccessibilityCommonToolExtKt.LJ("is dialog type");
                if (Build.VERSION.SDK_INT >= 28) {
                    IBaseConfig iBaseConfig2 = this.a;
                    Intrinsics.checkNotNullParameter(iBaseConfig2, "<this>");
                    view.setAccessibilityPaneTitle(iBaseConfig2.LIZIZ().LJIILIIL);
                    return;
                }
                AccessibilityCommonToolExtKt.LJ("api level is less 28, don't support");
            }
        }

        public final String LIZIZ(C563180Lw9 c563180Lw9) {
            List<C563160Lw7> list;
            Object next;
            if (c563180Lw9 != null && (list = c563180Lw9.LIZ) != null) {
                Iterator<T> it = list.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    List<C563140Lw5> list2 = ((C563160Lw7) next).LIZIZ;
                    if (list2 != null) {
                        list2.isEmpty();
                    }
                } else {
                    next = null;
                }
                C563160Lw7 c563160Lw7 = (C563160Lw7) next;
                if (c563160Lw7 != null) {
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(c563160Lw7.LIZ, null, null, null, 0, null, new ALambdaS897S0100000_13(this.b, 2), 31, null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("for type view clicked dynamic label = ");
                    sb.append(strJoinToString$default);
                    AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                    if (strJoinToString$default.length() != 0) {
                        return strJoinToString$default;
                    }
                }
            }
            AccessibilityCommonToolExtKt.LJ("not find match label");
            return null;
        }

        public final void LJFF(AccessibilityEvent accessibilityEvent) {
            List<CharSequence> text;
            String string;
            if (accessibilityEvent != null && (text = accessibilityEvent.getText()) != null && (!text.isEmpty())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPopulateAccessibilityEvent,add desc = ");
                IBaseConfig iBaseConfig = this.a;
                Intrinsics.checkNotNullParameter(iBaseConfig, "<this>");
                Object value = iBaseConfig.LIZIZ().LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                CharSequence contentDescription = ((AccessibilityNodeInfoCompat) value).getContentDescription();
                if (contentDescription == null || (string = contentDescription.toString()) == null) {
                    string = "";
                }
                sb.append(string);
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                for (CharSequence charSequence : text) {
                    try {
                        AccessibilityCommonToolExtKt.LIZLLL(new ALambdaS537S0200000_12((List) text, (List<CharSequence>) charSequence, (CharSequence) 0), ArraysKt___ArraysKt.contains(Config2AccessibilityDelegateGenerateProcessor.LIZIZ, charSequence.toString()));
                    } catch (Exception e) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Try exception occur ");
                        sb2.append(e.getMessage());
                        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
                    }
                }
            }
        }

        public AccessibilityDelegateComposite(Config2AccessibilityDelegateGenerateProcessor config2AccessibilityDelegateGenerateProcessor, IBaseConfig _config) {
            Intrinsics.checkNotNullParameter(_config, "_config");
            this.b = config2AccessibilityDelegateGenerateProcessor;
            this.a = _config;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(event, "event");
            super.onInitializeAccessibilityEvent(host, event);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInitializeAccessibilityEvent, host = ");
            sb.append(host);
            sb.append(", event = ");
            sb.append(event);
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            LJIIIIZZ(host, event);
        }

        public static String LIZJ(C563180Lw9 c563180Lw9, TextView textView) {
            List<C563160Lw7> list;
            Object next;
            if (textView == null) {
                return null;
            }
            if (c563180Lw9 != null && (list = c563180Lw9.LIZ) != null) {
                Iterator<T> it = list.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    List<C563140Lw5> list2 = ((C563160Lw7) next).LIZIZ;
                    if (list2 != null) {
                        list2.isEmpty();
                    }
                } else {
                    next = null;
                }
                C563160Lw7 c563160Lw7 = (C563160Lw7) next;
                if (c563160Lw7 != null) {
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(c563160Lw7.LIZ, null, null, null, 0, null, new ALambdaS897S0100000_13(textView, 3), 31, null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("for type view getLabelForText dynamic label = ");
                    sb.append(strJoinToString$default);
                    AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                    if (strJoinToString$default != null && strJoinToString$default.length() != 0) {
                        return strJoinToString$default;
                    }
                }
            }
            AccessibilityCommonToolExtKt.LJ("not find match label");
            return null;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(event, "event");
            super.onPopulateAccessibilityEvent(host, event);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPopulateAccessibilityEvent,host = ");
                sb.append(host);
                sb.append(", event = ");
                sb.append(event);
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                LJFF(event);
                LJIIIIZZ(host, event);
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Try exception occur ");
                sb2.append(e.getMessage());
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
            }
        }

        public final void LIZLLL(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            C563140Lw5 c563140Lw5;
            if (!(view instanceof ViewGroup)) {
                return;
            }
            IBaseConfig iBaseConfig = this.a;
            Intrinsics.checkNotNullParameter(iBaseConfig, "<this>");
            if (!iBaseConfig.LIZIZ().LJIIJJI) {
                return;
            }
            IBaseConfig iBaseConfig2 = this.a;
            Intrinsics.checkNotNullParameter(iBaseConfig2, "<this>");
            if (iBaseConfig2.LIZIZ().LJII) {
                AccessibilityCommonToolExtKt.LJ("before mergeNode, the config contains disableFocus flag, don't need merge");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccessibilitySupportType.Merge);
            sb.append(" : merge accessibility node for ");
            ViewGroup viewGroup = (ViewGroup) view;
            sb.append(viewGroup.getId());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            if (accessibilityNodeInfoCompat != null) {
                accessibilityNodeInfoCompat.setScreenReaderFocusable(true);
            }
            for (View view2 : ViewGroupKt.getChildren(viewGroup)) {
                IBaseConfig iBaseConfig3 = this.a;
                Intrinsics.checkNotNullParameter(iBaseConfig3, "<this>");
                C563140Lw5[] c563140Lw5Arr = iBaseConfig3.LIZIZ().LJI;
                if (c563140Lw5Arr != null) {
                    int length = c563140Lw5Arr.length;
                    int i = 0;
                    while (true) {
                        c563140Lw5 = null;
                        if (i >= length) {
                            break;
                        }
                        c563140Lw5 = c563140Lw5Arr[i];
                        if (c563140Lw5.LIZIZ == view2.getId()) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (c563140Lw5 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("find the view ");
                        sb2.append(view2.getId());
                        sb2.append(" in hide exclude focus");
                        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
                        if (Unit.INSTANCE != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("exclude the view ");
                            sb3.append(view2.getId());
                            sb3.append(" in hide exclude focus");
                            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb3));
                            view2.setImportantForAccessibility(1);
                        }
                    }
                    view2.setImportantForAccessibility(2);
                } else {
                    view2.setImportantForAccessibility(2);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            try {
                LIZ(host, info);
                LJI(info);
                LIZLLL(host, info);
                IBaseConfig iBaseConfig = this.a;
                Intrinsics.checkNotNullParameter(iBaseConfig, "<this>");
                iBaseConfig.LIZIZ().getClass();
                IBaseConfig iBaseConfig2 = this.a;
                Intrinsics.checkNotNullParameter(iBaseConfig2, "<this>");
                if (iBaseConfig2.LIZIZ().LJII) {
                    AccessibilityCommonToolExtKt.LJ("disableFocusNode");
                    info.setFocusable(false);
                    info.setScreenReaderFocusable(false);
                    host.setImportantForAccessibility(2);
                } else {
                    info.setScreenReaderFocusable(true);
                    host.setImportantForAccessibility(1);
                }
                IBaseConfig iBaseConfig3 = this.a;
                Intrinsics.checkNotNullParameter(iBaseConfig3, "<this>");
                if (iBaseConfig3.LIZIZ().LJIIIZ == SelectMode.Enable) {
                    AccessibilityCommonToolExtKt.LJ("enableSelect");
                    info.setSelected(true);
                    info.addAction(131072);
                } else {
                    IBaseConfig iBaseConfig4 = this.a;
                    Intrinsics.checkNotNullParameter(iBaseConfig4, "<this>");
                    if (iBaseConfig4.LIZIZ().LJIIIZ == SelectMode.Disable) {
                        AccessibilityCommonToolExtKt.LJ("disableSelect");
                        info.setSelected(false);
                    }
                }
                IBaseConfig iBaseConfig5 = this.a;
                Intrinsics.checkNotNullParameter(iBaseConfig5, "<this>");
                if (iBaseConfig5.LIZIZ().LJIIIIZZ) {
                    AccessibilityCommonToolExtKt.LJ("disableClick is true");
                    host.setClickable(false);
                }
                LJII(host);
                this.a.LIZIZ().getClass();
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Try exception occur ");
                sb.append(e.getMessage());
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onInitializeAccessibilityNodeInfo error = ");
                sb2.append(e);
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
            }
        }

        public final void LJIIIIZZ(View view, AccessibilityEvent accessibilityEvent) {
            String str;
            String strValueOf;
            boolean z;
            if (accessibilityEvent == null) {
                return;
            }
            try {
                if (accessibilityEvent.getEventType() == 1 || accessibilityEvent.getEventType() == 256) {
                    IBaseConfig iBaseConfig = this.a;
                    Intrinsics.checkNotNullParameter(iBaseConfig, "<this>");
                    if (!iBaseConfig.LIZIZ().LJII && view != null && view.getImportantForAccessibility() == 2) {
                        AccessibilityCommonToolExtKt.LJ("Force Set Accessibility_FOCUS");
                        accessibilityEvent.setAction(64);
                        view.setImportantForAccessibility(1);
                    }
                }
                IBaseConfig iBaseConfig2 = this.a;
                Intrinsics.checkNotNullParameter(iBaseConfig2, "<this>");
                if (iBaseConfig2.LIZIZ().LJIIIZ == SelectMode.Enable) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setSelectEnable = true, eventType = ");
                    int eventType = accessibilityEvent.getEventType();
                    if (eventType != 1) {
                        if (eventType != 4) {
                            if (eventType != 8) {
                                if (eventType != 128) {
                                    if (eventType == 256) {
                                        strValueOf = "TYPE_VIEW_HOVER_EXIT";
                                    } else {
                                        strValueOf = String.valueOf(eventType);
                                    }
                                } else {
                                    strValueOf = "TYPE_VIEW_HOVER_ENTER";
                                }
                            } else {
                                strValueOf = "TYPE_VIEW_FOCUSED";
                            }
                        } else {
                            strValueOf = "TYPE_VIEW_SELECTED";
                        }
                    } else {
                        strValueOf = "TYPE_VIEW_CLICKED";
                    }
                    sb.append(strValueOf);
                    AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                    if (accessibilityEvent.getEventType() != 1 && accessibilityEvent.getEventType() != 4 && accessibilityEvent.getEventType() != 65536) {
                        z = false;
                    } else {
                        z = true;
                    }
                    AccessibilityCommonToolExtKt.LIZLLL(new ALambdaS287S0300000_13(accessibilityEvent, this, view, 0), z);
                }
                IBaseConfig iBaseConfig3 = this.a;
                Intrinsics.checkNotNullParameter(iBaseConfig3, "<this>");
                List<C563190LwA> list = iBaseConfig3.LIZIZ().LJFF;
                if (list != null && !list.isEmpty()) {
                    if (accessibilityEvent.getEventType() != 1 && accessibilityEvent.getEventType() != 32768) {
                        return;
                    }
                    if ((view instanceof ViewGroup) && accessibilityEvent.getEventType() == 32768) {
                        boolean z2 = false;
                        for (View view2 : ViewGroupKt.getChildren((ViewGroup) view)) {
                            AccessibilityDelegateCompat accessibilityDelegate = ViewCompat.getAccessibilityDelegate(view2);
                            if (accessibilityDelegate != null && (accessibilityDelegate instanceof AccessibilityDelegateComposite)) {
                                IBaseConfig iBaseConfig4 = ((AccessibilityDelegateComposite) accessibilityDelegate).a;
                                Intrinsics.checkNotNullParameter(iBaseConfig4, "<this>");
                                ((AccessibilityDelegateComposite) accessibilityDelegate).LJ(accessibilityEvent, view2, iBaseConfig4.LIZIZ().LJFF, true);
                                z2 = true;
                            }
                        }
                        if (!z2) {
                            LJ(accessibilityEvent, view, list, false);
                            return;
                        }
                        return;
                    }
                    LJ(accessibilityEvent, view, list, false);
                    return;
                }
                if (accessibilityEvent.getEventType() == 1 && (view instanceof ViewGroup)) {
                    Iterator<View> it = ViewGroupKt.getChildren((ViewGroup) view).iterator();
                    while (it.hasNext()) {
                        AccessibilityDelegateCompat accessibilityDelegate2 = ViewCompat.getAccessibilityDelegate(it.next());
                        if (accessibilityDelegate2 != null && (accessibilityDelegate2 instanceof AccessibilityDelegateComposite)) {
                            IBaseConfig iBaseConfig5 = ((AccessibilityDelegateComposite) accessibilityDelegate2).a;
                            Intrinsics.checkNotNullParameter(iBaseConfig5, "<this>");
                            List<C563190LwA> list2 = iBaseConfig5.LIZIZ().LJFF;
                            if (list2 != null) {
                                for (C563190LwA c563190LwA : list2) {
                                    if (c563190LwA.LIZ == EventType.CLICK && (str = c563190LwA.LIZLLL) != null && str.length() != 0) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            ((ViewGroup) view).setAccessibilityPaneTitle(c563190LwA.LIZLLL);
                                        } else {
                                            ((ViewGroup) view).announceForAccessibility(c563190LwA.LIZLLL);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Try exception occur ");
                sb2.append(e.getMessage());
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            String string;
            Object obj;
            Object next;
            Object next2;
            boolean z;
            C563180Lw9 c563180Lw9;
            C563180Lw9 c563180Lw92;
            IBaseConfig iBaseConfig = this.a;
            Intrinsics.checkNotNullParameter(iBaseConfig, "<this>");
            Object value = iBaseConfig.LIZIZ().LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            CharSequence contentDescription = ((AccessibilityNodeInfoCompat) value).getContentDescription();
            if (contentDescription == null || (string = contentDescription.toString()) == null) {
                string = "";
            }
            if (string.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fillDescNode contentDesc = ");
                sb.append(string);
                sb.append(", host = ");
                sb.append(view);
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(string, "NEED_DYNAMIC_GET_LABEL_FLAG")) {
                    AccessibilityCommonToolExtKt.LJ("need dynamic get label");
                    IBaseConfig iBaseConfig2 = this.a;
                    Intrinsics.checkNotNullParameter(iBaseConfig2, "<this>");
                    String strLIZIZ = LIZIZ(iBaseConfig2.LIZIZ().LJ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("dynamic label = ");
                    sb2.append(strLIZIZ);
                    AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
                    if (strLIZIZ != null && accessibilityNodeInfoCompat != null) {
                        accessibilityNodeInfoCompat.setContentDescription(strLIZIZ);
                    }
                } else {
                    if (accessibilityNodeInfoCompat != null) {
                        accessibilityNodeInfoCompat.setContentDescription(string);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(AccessibilitySupportType.SetLabel);
                    sb3.append(" fillDescNode,desc = ");
                    sb3.append(string);
                    AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb3));
                }
            }
            IBaseConfig iBaseConfig3 = this.a;
            Intrinsics.checkNotNullParameter(iBaseConfig3, "<this>");
            List<C563190LwA> list = iBaseConfig3.LIZIZ().LJFF;
            if (list != null && !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C563190LwA) next).LIZ == EventType.MAP) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C563190LwA c563190LwA = (C563190LwA) next;
                if (c563190LwA != null) {
                    AccessibilityCommonToolExtKt.LJ("find text event config");
                    if (view instanceof TextView) {
                        AccessibilityCommonToolExtKt.LJ("host is TextView");
                        TextView textView = (TextView) view;
                        String string2 = textView.getText().toString();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("original text = ");
                        sb4.append(string2);
                        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb4));
                        if (string2 != null && string2.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            AccessibilityCommonToolExtKt.LJ("text is null or empty");
                            Map<String, C563180Lw9> map = c563190LwA.LIZJ;
                            if (map != null) {
                                c563180Lw92 = (C563180Lw9) MapsKt__MapsKt.getValue(map, EventTextType.DEFAULT.getValue());
                            } else {
                                c563180Lw92 = null;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("keyValue = ");
                            sb5.append(c563180Lw92);
                            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb5));
                            String strLIZJ = LIZJ(c563180Lw92, textView);
                            if (strLIZJ != null && strLIZJ.length() != 0 && accessibilityNodeInfoCompat != null) {
                                accessibilityNodeInfoCompat.setContentDescription(strLIZJ);
                            }
                        } else if (new Regex("[0-9]+").matches(string2)) {
                            Map<String, C563180Lw9> map2 = c563190LwA.LIZJ;
                            if (map2 != null) {
                                c563180Lw9 = (C563180Lw9) MapsKt__MapsKt.getValue(map2, EventTextType.NUMBER.getValue());
                            } else {
                                c563180Lw9 = null;
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("is number keyValue = ");
                            sb6.append(c563180Lw9);
                            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb6));
                            String strLIZJ2 = LIZJ(c563180Lw9, textView);
                            if (strLIZJ2 != null && strLIZJ2.length() != 0 && accessibilityNodeInfoCompat != null) {
                                accessibilityNodeInfoCompat.setContentDescription(strLIZJ2);
                            }
                        } else {
                            Map<String, C563180Lw9> map3 = c563190LwA.LIZJ;
                            if (map3 != null && map3.containsKey(string2)) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("map contains key = ");
                                sb7.append(string2);
                                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb7));
                                C563180Lw9 c563180Lw93 = (C563180Lw9) MapsKt__MapsKt.getValue(c563190LwA.LIZJ, string2);
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("keyValue = ");
                                sb8.append(c563180Lw93);
                                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb8));
                                String strLIZJ3 = LIZJ(c563180Lw93, textView);
                                if (strLIZJ3 != null && strLIZJ3.length() != 0 && accessibilityNodeInfoCompat != null) {
                                    accessibilityNodeInfoCompat.setContentDescription(strLIZJ3);
                                }
                            }
                        }
                    }
                } else {
                    AccessibilityCommonToolExtKt.LJ("not find text event config in fillDesc");
                }
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (((C563190LwA) next2).LIZ == EventType.CHECK) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                C563190LwA c563190LwA2 = (C563190LwA) next2;
                Iterator<T> it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next3 = it3.next();
                    if (((C563190LwA) next3).LIZ == EventType.UNCHECK) {
                        obj = next3;
                        break;
                    }
                }
                C563190LwA c563190LwA3 = (C563190LwA) obj;
                if (c563190LwA2 != null) {
                    AccessibilityCommonToolExtKt.LJ("find check event config in fillDesc");
                    if (view != 0 && (view instanceof Checkable) && ((Checkable) view).isChecked()) {
                        ViewCompat.setStateDescription(view, LIZIZ(c563190LwA2.LIZIZ));
                    }
                }
                if (c563190LwA3 != null) {
                    AccessibilityCommonToolExtKt.LJ("find uncheck event config in fillDesc");
                    if (view != 0 && (view instanceof Checkable) && !((Checkable) view).isChecked()) {
                        ViewCompat.setStateDescription(view, LIZIZ(c563190LwA3.LIZIZ));
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccessibilityDelegateComposite(Config2AccessibilityDelegateGenerateProcessor config2AccessibilityDelegateGenerateProcessor, IBaseConfig _config, View.AccessibilityDelegate originalAccessibilityDelegate) {
            super(originalAccessibilityDelegate);
            Intrinsics.checkNotNullParameter(_config, "_config");
            Intrinsics.checkNotNullParameter(originalAccessibilityDelegate, "originalAccessibilityDelegate");
            this.b = config2AccessibilityDelegateGenerateProcessor;
            this.a = _config;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[Catch: Exception -> 0x00d7, TryCatch #0 {Exception -> 0x00d7, blocks: (B:6:0x0007, B:8:0x000d, B:9:0x0011, B:11:0x0017, B:14:0x0025, B:16:0x002e, B:18:0x0032, B:19:0x003b, B:20:0x003e, B:22:0x0047, B:25:0x004f, B:27:0x0057, B:29:0x005d, B:31:0x0063, B:43:0x008c, B:32:0x0066, B:34:0x006c, B:36:0x0070, B:38:0x0079, B:40:0x0082, B:45:0x0092, B:46:0x0095, B:48:0x00a2, B:50:0x00a8, B:51:0x00ab, B:53:0x00b1, B:56:0x00bc, B:57:0x00bf, B:59:0x00cc, B:61:0x00d2), top: B:65:0x0007 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJ(android.view.accessibility.AccessibilityEvent r8, android.view.View r9, java.util.List<X.C563190LwA> r10, boolean r11) {
            /*
                Method dump skipped, instructions count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.Config2AccessibilityDelegateGenerateProcessor.AccessibilityDelegateComposite.LJ(android.view.accessibility.AccessibilityEvent, android.view.View, java.util.List, boolean):void");
        }
    }

    public final AccessibilityDelegateComposite LIZ(IBaseConfig config, View.AccessibilityDelegate accessibilityDelegate) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (accessibilityDelegate != null) {
            return new AccessibilityDelegateComposite(this, config, accessibilityDelegate);
        }
        return new AccessibilityDelegateComposite(this, config);
    }
}
