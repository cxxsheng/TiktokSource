package com.byted.cast.linkcommon.cybergarage.util;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;

/* loaded from: classes41.dex */
public final class Debug {
    public static Debug debug = new Debug();
    public static boolean enabled = false;
    public PrintStream out = System.out;

    public static final void off() {
        enabled = false;
    }

    public static final void on() {
        enabled = true;
    }

    public static Debug getDebug() {
        return debug;
    }

    public static boolean isOn() {
        return enabled;
    }

    public synchronized PrintStream getOut() {
        return this.out;
    }

    public synchronized void setOut(PrintStream printStream) {
        this.out = printStream;
    }

    public static final void message(String str) {
        if (enabled) {
            PrintStream out = debug.getOut();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CyberGarage message : ");
            sb.append(str);
            out.println(StringBuilderCache.release(sb));
        }
    }

    public static final void warning(String str) {
        PrintStream out = debug.getOut();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CyberGarage warning : ");
        sb.append(str);
        out.println(StringBuilderCache.release(sb));
    }

    public static final void warning(Exception exc) {
        warning(exc.getMessage());
        exc.printStackTrace(debug.getOut());
    }

    public static final void message(String str, String str2) {
        if (enabled) {
            debug.getOut().println("CyberGarage message : ");
        }
        debug.getOut().println(str);
        debug.getOut().println(str2);
    }

    public static final void warning(String str, Exception exc) {
        if (exc.getMessage() == null) {
            PrintStream out = debug.getOut();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CyberGarage warning : ");
            sb.append(str);
            sb.append(" START");
            out.println(StringBuilderCache.release(sb));
            exc.printStackTrace(debug.getOut());
            PrintStream out2 = debug.getOut();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CyberGarage warning : ");
            sb2.append(str);
            sb2.append(" END");
            out2.println(StringBuilderCache.release(sb2));
            return;
        }
        PrintStream out3 = debug.getOut();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CyberGarage warning : ");
        sb3.append(str);
        sb3.append(" (");
        sb3.append(exc.getMessage());
        sb3.append(")");
        out3.println(StringBuilderCache.release(sb3));
        exc.printStackTrace(debug.getOut());
    }
}
